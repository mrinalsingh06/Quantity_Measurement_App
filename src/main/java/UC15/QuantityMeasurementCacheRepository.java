package UC15;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class QuantityMeasurementCacheRepository implements IQuantityMeasurementRepository{

    private static QuantityMeasurementCacheRepository instance;
    static final String FILE_NAME = "quantity_measurements.dat";

    List<QuantityMeasurementEntity> quantityMeasurementEntityCache;

    private QuantityMeasurementCacheRepository() {
        quantityMeasurementEntityCache = new ArrayList<>();
    }

    public static QuantityMeasurementCacheRepository getInstance() {

        if (instance == null) {
            instance = new QuantityMeasurementCacheRepository();
        }

        return instance;
    }

    @Override
    public void save(QuantityMeasurementEntity entity) {

        File file = new File(FILE_NAME);

        try (FileOutputStream fos = new FileOutputStream(file, true);
             ObjectOutputStream oos =
                     file.exists() && file.length() > 0
                             ? new AppendableObjectOutputStream(fos)
                             : new ObjectOutputStream(fos)) {

            oos.writeObject(entity);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<QuantityMeasurementEntity> getAllMeasurements() {

        List<QuantityMeasurementEntity> measurements = new ArrayList<>();

        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return measurements;
        }

        try (FileInputStream fis = new FileInputStream(file);
             ObjectInputStream ois = new ObjectInputStream(fis)) {

            while (true) {
                QuantityMeasurementEntity entity =
                        (QuantityMeasurementEntity) ois.readObject();
                measurements.add(entity);
            }

        } catch (EOFException e) {
            return measurements;
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }

        return measurements;
    }

    private void savetoDisk(QuantityMeasurementEntity entity){
        try(            FileOutputStream fos = new FileOutputStream(FILE_NAME, true);
                        AppendableObjectOutputStream oos = new AppendableObjectOutputStream(fos);)
        {
            oos.writeObject(entity);
        }
        catch (IOException e){
            System.err.println("Error saving entity: " + e.getMessage());
        }
    }

    private void loadFromDisk(){
        File file = new File(FILE_NAME);
        if (!file.exists()){
            try(FileInputStream fis = new FileInputStream(FILE_NAME);
                ObjectInputStream ois = new ObjectInputStream(fis);) {
                while (true){
                    try {
                        QuantityMeasurementEntity entity = (QuantityMeasurementEntity) ois.readObject();
                        quantityMeasurementEntityCache.add(entity);
                    }
                    catch (IOException e){
                        break;
                    }
                }
                System.out.println("Loaded" + quantityMeasurementEntityCache.size()
                + "quantity measurement entities from storage");
            }
            catch (IOException | ClassNotFoundException ex){
                System.out.println("Error loading quantity measurement entites: " + ex.getMessage());
            }
        }
    }

}
