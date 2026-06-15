# 🚗 OOP Toll Plaza Simulation

A Java-based GUI simulation of a real-world toll plaza built using Object-Oriented Programming principles. Vehicles spawn randomly across 5 lanes, queue at barriers, pay tolls, and generate receipts — all in real time.

---

## 🎬 Splash Screen
When launched, the simulation displays a professional splash screen for 5 seconds before loading the main simulation window.

---

## ✨ Features

- 🚗 **3 Vehicle Types** — Car, Van, and Truck with different toll rates
- 🛣️ **5 Independent Lanes** — each with its own gate that can be opened/closed
- 🎫 **Live Receipts** — each vehicle generates a receipt with plate number, route, toll amount, and timestamp
- 📊 **Statistics Menu** — shows total count per vehicle type, most frequent vehicle, and total revenue collected
- 🎲 **Random Spawning** — vehicles appear randomly across lanes every 1.5 seconds
- 🚦 **Gate Control** — open/close individual lanes using buttons at the bottom

---

## 💰 Toll Rates

| Vehicle | Toll |
|---------|------|
| 🚗 Car   | Rs. 100 |
| 🚐 Van   | Rs. 200 |
| 🚛 Truck | Rs. 300 |

---

## 🗺️ Routes

- Lahore → Multan
- Islamabad → Faisalabad
- Wah Cantt → PIEAS

---

## 🏗️ Project Structure

```
TollPlaza Simulation System/
│
├── TollPlazaSimulation.java       # Entry point
├── TollPlazaSimulationMain.java   # Main simulation panel & UI
├── TollSplashScreen.java          # Splash screen on launch
├── Vehicle.java                   # Vehicle class (Car, Van, Truck)
├── VehicleManager.java            # Spawning, movement, gate logic
├── Statistics.java                # Tracks counts and revenue
│
├── images/
│   ├── car.png
│   ├── van.png
│   └── truck.png
│
└── Splashscreen.png
```

---

## 🚀 How to Run

### Prerequisites
- Java JDK 8 or above
- Git Bash or any terminal

### Steps

```bash
# Clone the repository
git clone https://github.com/aw9103/OOP-Toll-Plaza-Simulation.git

# Navigate into the project
cd OOP-Toll-Plaza-Simulation

# Compile all Java files
javac *.java

# Run the simulation
java TollPlazaSimulation
```

---

## 🎮 How to Use

1. Launch the simulation — splash screen appears for 5 seconds
2. Vehicles will start spawning randomly across the 5 lanes
3. By default all gates are **closed** — vehicles queue at the barrier
4. Click **Open Lane 1-5** buttons to open/close individual gates
5. When a gate opens, vehicles pass through and a receipt is generated on the right panel
6. Go to **Statistics → Show Vehicle Stats** in the menu to see the report

---

## 🧱 OOP Concepts Used

| Concept | Where Used |
|--------|------------|
| **Classes & Objects** | Vehicle, VehicleManager, Statistics |
| **Encapsulation** | Private fields with controlled access |
| **Inheritance** | JPanel extended in simulation & receipt panels |
| **Abstraction** | VehicleManager hides movement logic from UI |
| **Timers & Events** | Swing Timer for animation, ActionListener for buttons |

---

## 👨‍💻 Developed By

**Abdul Wadood** — BS Computer Science  
*OOP Course Project*
