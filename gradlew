#!/bin/zsh
# Simple gradle wrapper
which gradle >/dev/null 2>&1 || { echo >&2 "gradle is not installed. Aborting."; exit 1; }
exec gradle "$@"
