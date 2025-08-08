import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Inventory inventory = new Inventory();
        Scanner sc = new Scanner(System.in);

        // Seed sample data
        inventory.addVehicle(new Vehicle(1, "Toyota", "Corolla", 2019, "Prata", 95000.0, 45000.0, "available"));
        inventory.addVehicle(new Vehicle(2, "Honda", "Civic", 2018, "Preto", 88000.0, 60000.0, "available"));
        inventory.addVehicle(new Vehicle(3, "Fiat", "Cronos", 2020, "Branco", 70000.0, 20000.0, "sold"));

        while (true) {
            System.out.println("\n--- Sistema Automotivo ---");
            System.out.println("1 - Listar todos os veículos");
            System.out.println("2 - Cadastrar veículo");
            System.out.println("3 - Atualizar preço/quilometragem/status");
            System.out.println("4 - Remover veículo");
            System.out.println("5 - Filtrar por marca");
            System.out.println("6 - Filtrar por ano (faixa)");            
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            int opt = Integer.parseInt(sc.nextLine());

            if (opt == 0) break;
            if (opt == 1) {
                List<Vehicle> all = inventory.listAll();
                all.forEach(v -> System.out.println(v.toString()));
            } else if (opt == 2) {
                System.out.print("ID: "); int id = Integer.parseInt(sc.nextLine());
                System.out.print("Marca: "); String brand = sc.nextLine();
                System.out.print("Modelo: "); String model = sc.nextLine();
                System.out.print("Ano: "); int year = Integer.parseInt(sc.nextLine());
                System.out.print("Cor: "); String color = sc.nextLine();
                System.out.print("Preço: "); double price = Double.parseDouble(sc.nextLine());
                System.out.print("Quilometragem: "); double mileage = Double.parseDouble(sc.nextLine());
                inventory.addVehicle(new Vehicle(id, brand, model, year, color, price, mileage, "available"));
                System.out.println("Veículo cadastrado com sucesso.");
            } else if (opt == 3) {
                System.out.print("ID do veículo: "); int id = Integer.parseInt(sc.nextLine());
                Vehicle v = inventory.findById(id);
                if (v == null) { System.out.println("Veículo não encontrado."); continue; }
                System.out.print("Novo preço (ou ENTER para manter): "); String p = sc.nextLine();
                if (!p.isEmpty()) v.setPrice(Double.parseDouble(p));
                System.out.print("Nova quilometragem (ou ENTER para manter): "); String m = sc.nextLine();
                if (!m.isEmpty()) v.setMileage(Double.parseDouble(m));
                System.out.print("Novo status (available/sold) (ou ENTER para manter): "); String s = sc.nextLine();
                if (!s.isEmpty()) v.setStatus(s);
                System.out.println("Veículo atualizado.");                
            } else if (opt == 4) {
                System.out.print("ID para remover: "); int id = Integer.parseInt(sc.nextLine());
                inventory.removeById(id);
                System.out.println("Veículo removido (se existia).");
            } else if (opt == 5) {
                System.out.print("Marca para filtrar: "); String brand = sc.nextLine();
                List<Vehicle> res = inventory.filterByBrand(brand);
                res.forEach(System.out::println);
            } else if (opt == 6) {
                System.out.print("Ano inicial: "); int from = Integer.parseInt(sc.nextLine());
                System.out.print("Ano final: "); int to = Integer.parseInt(sc.nextLine());
                List<Vehicle> res = inventory.filterByYearRange(from, to);
                res.forEach(System.out::println);
            } else {
                System.out.println("Opção inválida.");
            }
        }
        sc.close();
    }
}