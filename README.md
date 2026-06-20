# RouteWise Delivery Optimizer

A Kotlin CLI that builds an efficient last-mile delivery route from a CSV file of stops. It starts with a nearest-neighbor route and then improves it with a 2-opt local search pass while preserving capacity and time-window reporting.

## Why this impresses recruiters

This project signals algorithmic thinking and product awareness: it translates messy operational data into an explainable route plan, uses data classes and pure functions, includes deterministic tests, and exposes a CLI that a non-engineer could demo.

## Features

- Reads stop coordinates, parcel demand, service time, and due-time constraints from CSV.
- Builds an initial route using nearest-neighbor selection.
- Improves route distance with 2-opt local search.
- Calculates ETA, lateness, load, total distance, and route summary.
- Includes tests for distance math, optimization improvement, and CSV parsing.

## Tech stack

Kotlin/JVM 2.4.0, Java 21, Gradle 9.5.1, GitHub Actions.

## Run

```bash
gradle run --args="sample/stops.csv --capacity=25"
```

## Test

```bash
gradle test
```

## Example output

```text
RouteWise plan
Vehicle capacity: 25
Stops: DEPOT -> S3 -> S1 -> S2 -> S5 -> S4 -> DEPOT
Distance: 23.8 km
Late stops: 1
```

## GitHub push

```bash
git init
git add .
git commit -m "Initial commit: RouteWise Delivery Optimizer"
git branch -M main
git remote add origin https://github.com/<your-username>/routewise-delivery-optimizer.git
git push -u origin main
```
