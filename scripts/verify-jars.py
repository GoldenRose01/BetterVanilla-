#!/usr/bin/env python3
"""Checks the single BetterVanilla+ JAR produced by `./gradlew build`.

The JAR must:
  * exist exactly once under `core/build/libs` (sources excluded);
  * have a fabric.mod.json with id `bettervanilla`, no unexpanded ${...} placeholders and the expected version;
  * contain every feature package and every mixin config listed in fabric.mod.json;
  * list only entrypoint classes that exist in the JAR.
Exits non-zero on any failure.
"""
import argparse
import glob
import json
import os
import sys
import zipfile

FEATURE_PACKAGES = [
    "beacon", "cauldrons", "dyes", "elevators", "farmtools", "glisteringmelon", "keepinventory",
    "recipes", "sniffer", "trainingdummy", "treecut", "underwatertorch", "villagertrade",
]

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

    jars = [j for j in glob.glob(os.path.join(args.root, "**", "build", "libs", "*.jar"), recursive=True)
            if not j.endswith("-sources.jar")]
    if len(jars) != 1:
        failures.append(f"expected exactly one mod JAR, found {len(jars)}: {[os.path.basename(j) for j in jars]}")
    for jar in sorted(jars):
        name = os.path.basename(jar)
        with zipfile.ZipFile(jar) as z:
            names = set(z.namelist())
            if "fabric.mod.json" not in names:
                failures.append(f"{name}: missing fabric.mod.json")
                continue
            meta = json.loads(z.read("fabric.mod.json"))
            if meta["id"] != "bettervanilla":
                failures.append(f"{name}: mod id is {meta['id']}, expected bettervanilla")
            if "${" in json.dumps(meta):
                failures.append(f"{name}: unexpanded placeholder in fabric.mod.json")
            if meta["version"] != expected_version:
                failures.append(f"{name}: version {meta['version']} != {expected_version}")
            for pkg in FEATURE_PACKAGES:
                if not any(n.startswith(f"it/bettervanilla/{pkg}/") and n.endswith(".class") for n in names):
                    failures.append(f"{name}: feature package '{pkg}' missing")
            if "it.bettervanilla.core.BetterVanillaCore" not in meta.get("entrypoints", {}).get("main", []):
                failures.append(f"{name}: core entrypoint BetterVanillaCore missing")
            for mixin in meta.get("mixins", []):
                # Fabric also accepts {"config": ..., "environment": ...} entries.
                mixin = mixin["config"] if isinstance(mixin, dict) else mixin
                if mixin not in names:
                    failures.append(f"{name}: mixin config {mixin} missing")
            for entries in meta.get("entrypoints", {}).values():
                for entry in entries:
                    cls = entry if isinstance(entry, str) else entry["value"]
                    if cls.replace(".", "/") + ".class" not in names:
                        failures.append(f"{name}: entrypoint class {cls} missing")

    for f in failures:
        print("FAIL:", f)
    if failures:
        sys.exit(1)
    print(f"OK: 1 mod JAR verified at version {expected_version}: {os.path.basename(jars[0])}")

if __name__ == "__main__":
    main()
