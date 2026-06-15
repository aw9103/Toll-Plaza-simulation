class Statistics { 
 private int car = 0, van = 0, truck = 0; 
 void add(String type) { 
  if (type.equals("Car")) car++; 
  else if (type.equals("Van")) van++; 
  else if (type.equals("Truck")) truck++; 
 } 
 String getReport() { 
  String maxType = "Car"; 
  if (van >= car && van >= truck) maxType = "Van"; 
  if (truck >= car && truck >= van) maxType = "Truck"; 
  return "--- Statistics ---\nCars: " + car + "\nVans: " + van 
         + "\nTrucks: " + truck + "\nMost Frequent: " + maxType 
                               + "\nTotal Revenue: Rs. " + (car*100 + van*200 + truck*300); 
 } 
}