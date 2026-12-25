#!/usr/bin/env bash
source "$(dirname "$0")/lib.sh"

launch
shot lessons "Coroutines 101"
tap "2. async and await"
tap "Run"
sleep 5
shot async "The lesson has ended."
tap "All lessons"
tap "4. Dispatchers"
tap "Run"
sleep 2
shot dispatchers "The lesson has ended."
