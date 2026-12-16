# ShindoClient Addon API

Public API for Shindo Client addons. Pure Java 8, no Minecraft or client classes.

## Publish locally

    ./gradlew publishToMavenLocal

## Use in an addon

    compileOnly("com.shindoclient:AddonAPI:v0.1.0")

`compileOnly` matters: the client ships these classes at runtime, never bundle them in your addon.

## Versioning

`AddonApi.VERSION` grows when the API gains or breaks something. An addon declares the version it was built
against in `shindo.addon.json` (`"api"`); older clients refuse to load it.

Methods prefixed with `host` and `EventBus.post` are for the client only.
