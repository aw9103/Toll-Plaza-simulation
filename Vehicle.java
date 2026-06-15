import javax.swing.*;
import java.awt.*;
import java.util.Random;
class Vehicle { 
int x, y, lane, toll, width, height; 
String type, plate, route; 
public Color color; 
boolean passed = false; 
public Image image; 
private static final String[] VEHICLE_TYPES = {"Car", "Van", "Truck"}; 
private static final String[] IMAGE_PATHS = {"images/car.png", "images/truck.png", 
"images/van.png"}; 
private static final Color[] COLORS = {Color.BLUE, Color.GREEN, Color.ORANGE}; 
private static final String[] ROUTES = {"Lahore -> Multan","Islamabad -> Faisalabad", "Wah Cantt ->   PIEAS"}; 
private static Random rand = new Random(); 
Vehicle(int x, int y, int lane) { 
this.x = x; 
this.y = y; 
  this.lane = lane; 
  plate = "LE" + (1000 + rand.nextInt(9000)); 
  route = ROUTES[rand.nextInt(ROUTES.length)]; 
  int vehicleType = rand.nextInt(3); 
  type = VEHICLE_TYPES[vehicleType]; 
  color = COLORS[vehicleType]; 
  toll = vehicleType == 0 ? 100 : vehicleType == 1 ? 200 : 300; 
  if (type.equals("Car")) { 
   width = 80; 
   height = 76; 
  } 
  else if (type.equals("Van")) { 
   width = 75; 
   height = 80; 
  } 
  else { 
   width = 55; 
   height = 70; 
  } 
 
  try { 
   image = new ImageIcon(IMAGE_PATHS[vehicleType]).getImage(); 
  } catch (Exception e) { 
   System.err.println("Missing image: " + IMAGE_PATHS[vehicleType]); 
  } 
} 
public void draw(Graphics g) { 
if (image != null) { 
g.drawImage(image, x - width/2, y, width, height, null); 
} else { 
} 
} 
} 