#!/bin/zsh
set -euo pipefail
cd -- "${0:A:h}/.."
SIDE_TAB_ROOT="$PWD"
source "$SIDE_TAB_ROOT/tools/env.sh"
mkdir -p checks/jvm
javac -d checks/jvm app/src/dev/vlad/ainote2sidetab/{AppCatalog,RecentAppOrder,EdgePosition,EdgeTouch}.java tests/*Test.java
for test_file in tests/*Test.java; do java -cp checks/jvm dev.vlad.ainote2sidetab.${test_file:t:r}; done
