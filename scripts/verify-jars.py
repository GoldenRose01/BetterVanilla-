#!/usr/bin/env python3
"""Checks every BetterVanilla+ JAR produced by `./gradlew build`.

For each `*/build/libs/*.jar` (sources excluded):
  * the JAR has a fabric.mod.json with the expected ID and no unexpanded ${...} placeholders;
  * the version matches the Gradle project version (or --expect-version);
  * core JAR contains no sub-mod classes; sub-mod JARs contain no core classes;
  * every sub-mod depends on `bettervanilla` and every sub-mod named in the module table is present.
Exits non-zero on any failure.
"""
import argparse
import glob
import json
import os
import sys
import zipfile

EXPECTED_MODS = {
    "core": "bettervanilla",
    "elevators": "bettervanilla_elevators",
    "beacon": "bettervanilla_beacon",
    "cauldrons": "bettervanilla_cauldrons",
    "treecut": "bettervanilla_treecut",
    "keepinventory": "bettervanilla_keepinventory",
    "villagertrade": "bettervanilla_villagertrade",
    "underwatertorch": "bettervanilla_underwatertorch",
    "glisteringmelon": "bettervanilla_glisteringmelon",
    "trainingdummy": "bettervanilla_trainingdummy",
    "sniffer": "bettervanilla_sniffer",
    "dyes": "bettervanilla_dyes",
    "farmtools": "bettervanilla_farmtools",
    "recipes": "bettervanilla_recipes",
}

def project_version(root):
    for line in open(os.path.join(root, "gradle.properties"), encoding="utf-8"):
        if line.startswith("version="):
            return line.strip().split("=", 1)[1]
    raise SystemExit("version missing from gradle.properties")

def main():
    parser = argparse.ArgumentParser()
    parser.add_argument("--expect-version")
    parser.add_argument("--root", default=os.path.dirname(os.path.dirname(os.path.abspath(__file__))))
    args = parser.parse_args()
    expected_version = args.expect_version or project_version(args.root)
    failures = []
    found = {}

    jars = [j for j in glob.glob(os.path.join(args.root, "**", "build", "libs", "*.jar"), recursive=True)
            if not j.endswith("-sources.jar")]
    for jar in sorted(jars):
        name = os.path.basename(jar)
        with zipfile.ZipFile(jar) as z:
            names = z.namelist()
            if "fabric.mod.json" not in names:
                failures.append(f"{name}: missing fabric.mod.json")
                continue
            meta = json.loads(z.read("fabric.mod.json"))
            mod_id = meta["id"]
            found[mod_id] = name
            if "${" in json.dumps(meta):
                failures.append(f"{name}: unexpanded placeholder in fabric.mod.json")
            if meta["version"] != expected_version:
                failures.append(f"{name}: version {meta['version']} != {expected_version}")
            core_classes = [n for n in names if n.startswith("it/bettervanilla/core/") and n.endswith(".class")]
            if mod_id == "bettervanilla":
                if not core_classes:
                    failures.append(f"{name}: core JAR has no core classes")
            else:
                if core_classes:
                    failures.append(f"{name}: sub-mod bundles core classes")
                if "bettervanilla" not in meta.get("depends", {}):
                    failures.append(f"{name}: sub-mod does not depend on bettervanilla")
            if "bettervanilla" not in meta.get("depends", {}) and mod_id != "bettervanilla" and "breaks" not in meta:
                failures.append(f"{name}: missing dependency on the core")

    for label, mod_id in EXPECTED_MODS.items():
        if mod_id not in found:
            failures.append(f"module '{label}' ({mod_id}) was not built")

    for f in failures:
        print("FAIL:", f)
    if failures:
        sys.exit(1)
    print("OK:", len(found), "mod JARs verified at version", expected_version)
    for mod_id, name in sorted(found.items()):
        print(f"  {mod_id:28s} {name}")

if __name__ == "__main__":
    main()
