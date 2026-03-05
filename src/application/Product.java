package application;

import javafx.beans.property.*;

public class Product {
    private final IntegerProperty id;
    private final StringProperty name;
    private final StringProperty pic;
    private final IntegerProperty count;

    public Product(int id, String name, String pic, int count) {
        this.id = new SimpleIntegerProperty(id);
        this.name = new SimpleStringProperty(name);
        this.pic = new SimpleStringProperty(pic);
        this.count = new SimpleIntegerProperty(count);
    }

    // Getters for properties
    public int getId() {
        return id.get();
    }

    public IntegerProperty idProperty() {
        return id;
    }

    public String getName() {
        return name.get();
    }

    public StringProperty nameProperty() {
        return name;
    }

    public String getPic() {
        return pic.get();
    }

    public StringProperty picProperty() {
        return pic;
    }

    public int getCount() {
        return count.get();
    }

    public IntegerProperty countProperty() {
        return count;
    }
}
