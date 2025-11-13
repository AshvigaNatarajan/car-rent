package car.service;

import car.main.Car;
import car.exception.AppException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class CarService {
    private final List<Car> cars = new ArrayList<>();

    public CarService() {
        seedCars();
    }

    private void seedCars() {
        cars.add(new Car(1, "Maruti Alto", 1200));
        cars.add(new Car(2, "Hyundai i20", 1800));
        cars.add(new Car(3, "Toyota Innova", 3500));
    }

    public List<Car> listCars() {
        return new ArrayList<>(cars);
    }

    public void rentCar(int id, String rentDate, int days) throws AppException {
        Car car = findById(id);
        if (!car.isAvailable()) throw new AppException("Car is already rented.");

        car.setAvailable(false);
        car.setRentDate(rentDate);
        double total = days * car.getPricePerDay();
        car.setTotalPrice(total);
        car.setReturnDate("Pending");
    }

    public void returnCar(int id, String returnDate) throws AppException {
        Car car = findById(id);
        if (car.isAvailable()) throw new AppException("Car is not currently rented.");
        car.setAvailable(true);
        car.setReturnDate(returnDate);
    }

    private Car findById(int id) throws AppException {
        Optional<Car> opt = cars.stream().filter(c -> c.getId() == id).findFirst();
        if (opt.isEmpty()) throw new AppException("Car with id " + id + " not found.");
        return opt.get();
    }
}
