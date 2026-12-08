import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javax.imageio.ImageIO;
import javax.swing.*;

// This panel represents the animated part of the view with the car images.

public class DrawPanel extends JPanel {
    static final int CAR_WIDTH = 100;
    static final int CAR_HEIGHT = 60;

    private List<Car> cars = new ArrayList<>();

    // images that are already loaded, so each picture is only read once
    private final ArrayList<String> imageNames = new ArrayList<>();
    private final ArrayList<BufferedImage> images = new ArrayList<>();

    // Initializes the panel
    public DrawPanel(int x, int y) {
        this.setDoubleBuffered(true);
        this.setPreferredSize(new Dimension(x, y));
        this.setBackground(Color.green);
    }

    void setCars(List<Car> cars) {
        this.cars = cars;
    }

    private BufferedImage getImage(String modelName) {
        int index = imageNames.indexOf(modelName);
        if (index != -1) {
            return images.get(index);
        }
        BufferedImage image = null;
        // Print an error message in case file is not found with a try/catch block
        try {
            image = ImageIO.read(DrawPanel.class.getResourceAsStream("pics/" + modelName + ".jpg"));
        } catch (IOException ex) {
            ex.printStackTrace();
        }
        imageNames.add(modelName);
        images.add(image);
        return image;
    }

    // This method is called each time the panel updates/refreshes/repaints itself
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        for (Car car : cars) {
            int x = (int) Math.round(car.getX());
            // flip y, otherwise "up" goes down on the screen
            int y = getHeight() - CAR_HEIGHT - (int) Math.round(car.getY());
            g.drawImage(getImage(car.getModelName()), x, y, null); // see javadoc for more info on the parameters
        }
    }
}
