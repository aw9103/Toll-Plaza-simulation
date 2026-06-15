import javax.swing.*; 

public class TollPlazaSimulation { 
public static void main(String[] args) { 
TollSplashScreen.main(args); 
 try {
            Thread.sleep(200);
        } catch (Exception e) {
            e.printStackTrace();
        }
SwingUtilities.invokeLater(() -> { 
JFrame frame = new JFrame("Toll Plaza Simulation"); 
TollPlazaSimulationMain simulation = new TollPlazaSimulationMain(); 
frame.add(simulation); 
JMenuBar menuBar = new JMenuBar(); 
JMenu statsMenu = new JMenu("Statistics"); 
JMenuItem showStats = new JMenuItem("Show Vehicle Stats"); 
showStats.addActionListener(e -> JOptionPane.showMessageDialog(simulation, 
simulation.getStats().getReport())); 
statsMenu.add(showStats); 
menuBar.add(statsMenu); 
frame.setJMenuBar(menuBar); 
frame.pack(); 
frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); 
frame.setLocationRelativeTo(null); 
frame.setVisible(true); 
}); 
} 
} 