#!/usr/bin/env bash
# Lance gh avec le token du .env du checkout principal, sans changer le compte gh actif du poste.
set -euo pipefail
racine="$(dirname "$(git rev-parse --path-format=absolute --git-common-dir)")"
[ -f "${racine}/.env" ] || { echo "fichier .env absent du checkout principal" >&2; exit 1; }
GH_TOKEN="$(sed -n 's/^GH_TOKEN=//p' "${racine}/.env" | tr -d '\r')"
[ -n "${GH_TOKEN}" ] || { echo "GH_TOKEN absent du .env" >&2; exit 1; }
export GH_TOKEN
exec gh "$@"
