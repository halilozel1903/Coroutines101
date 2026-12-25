# Coroutines 101

[![CI](https://github.com/halilozel1903/Coroutines101/actions/workflows/ci.yml/badge.svg)](https://github.com/halilozel1903/Coroutines101/actions/workflows/ci.yml)

Ten short lessons about Kotlin coroutines that you can read, run and watch. The app prints every step with the time it happened, so you can see what waits and what runs at the same time.

## Screenshots

| Lessons | async and await | Dispatchers |
| :---: | :---: | :---: |
| <img src="docs/screenshots/lessons.png" width="220" alt="Lessons"> | <img src="docs/screenshots/async.png" width="220" alt="async and await"> | <img src="docs/screenshots/dispatchers.png" width="220" alt="Dispatchers"> |

## Lessons

| Lesson | What you see |
| --- | --- |
| [launch](app/src/main/java/com/halil/ozel/coroutines101/lessons/Starting.kt) | A coroutine that no line waits for |
| [async and await](app/src/main/java/com/halil/ozel/coroutines101/lessons/Starting.kt) | Two downloads at the same time |
| [Suspend functions](app/src/main/java/com/halil/ozel/coroutines101/lessons/Starting.kt) | The same downloads, one after the other |
| [Dispatchers](app/src/main/java/com/halil/ozel/coroutines101/lessons/Scopes.kt) | Main, IO and Default, with the names of their threads |
| [coroutineScope](app/src/main/java/com/halil/ozel/coroutines101/lessons/Scopes.kt) | An inner scope that waits for its own children |
| [runBlocking](app/src/main/java/com/halil/ozel/coroutines101/lessons/Scopes.kt) | A blocked thread, and when that is fine |
| [GlobalScope](app/src/main/java/com/halil/ozel/coroutines101/lessons/Starting.kt) | A coroutine that no one waits for |
| [Cancellation](app/src/main/java/com/halil/ozel/coroutines101/lessons/Stopping.kt) | A job that stops and cleans up |
| [Timeout](app/src/main/java/com/halil/ozel/coroutines101/lessons/Stopping.kt) | Work that takes too long |
| [Exceptions](app/src/main/java/com/halil/ozel/coroutines101/lessons/Stopping.kt) | `coroutineScope` next to `supervisorScope` |

The [tests](app/src/test/java/com/halil/ozel/coroutines101/LessonsTest.kt) check the order of the lines and the time they take. They use virtual time from `kotlinx-coroutines-test`, so a delay of three seconds takes no time.

## Run it

Open the project in a current Android Studio and run the `app` configuration, or build it from the command line with JDK 21:

```bash
git clone https://github.com/halilozel1903/Coroutines101.git
cd Coroutines101
./gradlew installDebug
```

## Support

If this project helped you, you can [buy me a coffee](https://www.buymeacoffee.com/halilozel1903).

## License

MIT, see [LICENSE](LICENSE).
