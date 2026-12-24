import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class MenuRepository {
    private static final String FILE_NAME = "menumint.dat";

    public void save(List<MenuItem> items) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(items);
        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }

    public List<MenuItem> load() {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return new ArrayList<>();
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            Object raw = ois.readObject();
            if (!(raw instanceof List<?> rawList)) {
                System.out.println("Error loading data: unexpected file format.");
                return new ArrayList<>();
            }

            List<MenuItem> items = new ArrayList<>(rawList.size());
            for (Object element : rawList) {
                if (element instanceof MenuItem item) {
                    items.add(item);
                } else {
                    System.out.println("Error loading data: invalid item in menu file.");
                    return new ArrayList<>();
                }
            }
            return items;
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading data: " + e.getMessage());
            return new ArrayList<>();
        }
    }
}