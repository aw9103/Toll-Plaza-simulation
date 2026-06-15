import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.List;
public class VehicleManager { 
private ArrayList<Vehicle> vehicles = new ArrayList<>(); 
private boolean[] gateOpen = new boolean[5]; 
private Statistics stats = new Statistics(); 
private ArrayList<String> receipts = new ArrayList<>(); 
private Random rand = new Random(); 
private final int BARRIER_Y = 245; 
void addRandomVehicle() { 
int lane = rand.nextInt(5); 
if (canAddVehicle(lane)) { 
vehicles.add(new Vehicle(100 + lane*185 + 100, -75, lane)); 
} 
} 
private boolean canAddVehicle(int lane) { 
for (Vehicle v : vehicles) { 
   if (v.lane == lane && v.y < 25) return false; 
  } 
  return true; 
 } 
 void updateVehicles() { 
  List<Vehicle> toRemove = new ArrayList<>(); 
  vehicles.sort((a,b) -> a.lane == b.lane ? a.y - b.y : a.lane - b.lane); 
  for (Vehicle v : vehicles) { 
   boolean canMove = true; 
   if (v.y + 75 >= BARRIER_Y) { 
    if (gateOpen[v.lane]) { 
     if (!v.passed) { 
      SimpleDateFormat sdf = new 
SimpleDateFormat("dd/MM/yyyy HH:mm:ss"); 
      String receipt = "<html><font color='" + 
String.format("#%02x%02x%02x", v.color.getRed(), v.color.getGreen(), v.color.getBlue()) 
                       + "'>" + v.type + " " + v.plate + "</font> - Rs." + 
v.toll + "<br>" 
                       + "<font size='2'>" + v.route + "<br>" + 
sdf.format(new Date()) + "</font></html>"; 
      receipts.add(receipt); 
      if (receipts.size() > 10) receipts.remove(0); 
      stats.add(v.type); 
      v.passed = true; 
     } 
    } else { 
     v.y = BARRIER_Y - 75; 
     canMove = false; 
    } 
   } 
   if (canMove) v.y += 2; 
   if (v.y > 700) toRemove.add(v); 
  } 
  vehicles.removeAll(toRemove); 
 } 
 public void drawVehicles(Graphics g) { 
  for (Vehicle v : vehicles) v.draw(g); 
 } 
 public void toggleGate(int lane) { 
  gateOpen[lane] = !gateOpen[lane]; 
 } 
 public boolean isGateOpen(int lane) { 
  return gateOpen[lane]; 
 } 
 public int getBarrierY() { 
  return BARRIER_Y; 
 } 
 public Statistics getStats() { 
  return stats; 
 } 
 List<String> getReceipts() { 
  return receipts; 
} 
}