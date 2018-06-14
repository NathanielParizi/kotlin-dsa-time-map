# Time-Based Key-Value Store in Kotlin

Append timestamps in strictly increasing order per key. Look up the last version at or before the requested time using binary search.

## Big O complexity

For bounded key costs, set takes O(1) expected amortized time; get takes O(log(h+2)) expected time for h versions. Space is O(N) entries plus retained strings.

## Run the example and tests

```sh
kotlinc Solution.kt Tests.kt -d example.jar
kotlin -classpath example.jar SolutionKt
kotlin -classpath example.jar Tests
```

Example output

```text
draft
```
