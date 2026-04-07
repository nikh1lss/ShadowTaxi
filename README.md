# Shadow Taxi

A 2D taxi driving game built in Java using the [Bagel](https://gitlab.eng.unimelb.edu.au/emcmurtry/bagel-public) (Basic Academic Game Engine Library) framework. Drive a taxi, pick up passengers, complete trips, and earn money while dodging enemy cars and environmental hazards.

## Gameplay

- **Objective:** Earn at least $500.00 by completing passenger trips before running out of frames (15,000 max).
- **Controls:** Use the **arrow keys** to move the taxi. Press **Enter** to navigate menus and **Escape** to quit.
- **Passengers:** Passengers appear along the road with a priority level (1-3) that determines the trip fare. Stop near a passenger to pick them up, then drive them to their destination flag.
- **Hazards:**
  - **Other Cars** spawn randomly and cause damage on collision.
  - **Enemy Cars** spawn less frequently and shoot fireballs at nearby objects.
  - **Weather** alternates between sunny and rainy conditions. Rain increases the priority (and fare) for passengers carrying umbrellas.
- **Power-ups:**
  - **Coins** - temporarily boost trip earnings.
  - **Invincibility Stars** - grant temporary invincibility to the taxi.
- **Health:** The taxi, driver, and passengers all have health bars. If the taxi is destroyed, a new one spawns and the driver must walk to it. The game ends immediately if the driver or any passenger dies.

## Project Structure

```
ShadowTaxi/
├── src/                    # Java source files
│   ├── ShadowTaxi.java     # Main game entry point
│   ├── GamePlayScreen.java  # Core gameplay logic
│   ├── HomeScreen.java      # Title screen
│   ├── PlayerInfoScreen.java# Name input screen
│   ├── GameEndScreen.java   # Win/lose screen with high scores
│   ├── Taxi.java            # Player-controlled taxi
│   ├── Driver.java          # Driver character
│   ├── Passenger.java       # Passenger NPCs with travel plans
│   ├── EnemyCar.java        # Hostile cars that shoot fireballs
│   ├── OtherCar.java        # Neutral traffic cars
│   ├── Coin.java / Star.java# Power-up collectibles
│   ├── Fireball.java        # Enemy projectile
│   ├── Trip.java / TravelPlan.java # Trip and fare logic
│   └── ...                  # Supporting classes (effects, utilities, etc.)
└── res/                    # Game resources
    ├── app.properties       # Game configuration (speeds, health, positions)
    ├── message_en.properties# UI text strings
    ├── gameObjects.csv      # Initial positions of all game objects
    ├── gameWeather.csv      # Weather schedule (sunny/rainy frame ranges)
    ├── scores.csv           # Persistent high score storage
    └── *.png / *.ttf        # Sprites and font
```

## Requirements

- Java 11+
- [Bagel](https://gitlab.eng.unimelb.edu.au/emcmurtry/bagel-public) library (SWEN20003 game engine)

## Build

Compile and run with the Bagel library on the classpath:

```bash
javac -cp "path/to/bagel.jar" src/*.java
java -cp "path/to/bagel.jar:src" ShadowTaxi
```

## Credits

- Passenger and Driver sprites by [chasersgaming](https://opengameart.org/content/npc-characters-20)
- Trip End Flag designed by [Freepik](http://www.freepik.com)
- Blood image by PWL
- Rain droplets by Jordan Irwin (AntumDeluge) & Kimmo Rundelin (kiheru) - [OpenGameArt](https://opengameart.org/node/134019)
- "8 bit revival" font by Jeff George
