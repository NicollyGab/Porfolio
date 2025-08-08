import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Inventory {
    private List<Vehicle> vehicles = new ArrayList<>();

    public void addVehicle(Vehicle v) {
        vehicles.add(v);
    }

    public List<Vehicle> listAll() {
        return vehicles;
    }

    public Vehicle findById(int id) {
        for (Vehicle v : vehicles) {
            if (v.getId() == id) return v;
        }
        return null;
    }

    public List<Vehicle> filterByBrand(String brand) {
        return vehicles.stream().filter(v -> v.getBrand().equalsIgnoreCase(brand)).collect(Collectors.toList());
    }

    public List<Vehicle> filterByYearRange(int from, int to) {
        return vehicles.stream().filter(v -> v.getYear() >= from && v.getYear() <= to).collect(Collectors.toList());
    }

    public void removeById(int id) {
        vehicles.removeIf(v -> v.getId() == id);
    }
}