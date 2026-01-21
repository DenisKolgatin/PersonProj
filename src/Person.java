import java.util.OptionalInt;

public class Person {
    private final String name;
    private final String surname;
    private Integer age; // используем Integer, чтобы age может быть null (неизвестен)
    private String address;

    Person(PersonBuilder builder) {
        this.name = builder.name;
        this.surname = builder.surname;
        this.age = builder.age;
        this.address = builder.address;
    }

    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

    public boolean hasAge() {
        return age != null;
    }

    public OptionalInt getAge() {
        if (age == null) {
            throw new IllegalStateException("Возраст неизвестен");
        }
        return OptionalInt.of(age);
    }

    public boolean hasAddress() {
        return address != null;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void happyBirthday() {
        if (age == null) {
            throw new IllegalStateException("Возраст неизвестен, нельзя отпраздновать день рождения");
        }
        age = age + 1;
    }

    public PersonBuilder newChildBuilder() {
        PersonBuilder builder = new PersonBuilder();
        builder.setSurname(this.surname);           // фамилия от родителя
        // Возраст НЕ устанавливаем → остаётся null
        if (this.hasAddress()) {                    // лучше через hasAddress()
            builder.setAddress(this.getAddress());
        }
        return builder;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Person{name='").append(name).append("', surname='").append(surname).append("'");
        if (hasAge()) {
            sb.append(", age=").append(age);
        } else {
            sb.append(", age=unknown");
        }
        if (hasAddress()) {
            sb.append(", address='").append(address).append("'");
        } else {
            sb.append(", address=unknown");
        }
        sb.append("}");
        return sb.toString();
    }
}
