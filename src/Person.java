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

    public int getAge() {
        if (age == null) {
            throw new IllegalStateException("Возраст неизвестен");
        }
        return age;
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
        builder.setSurname(this.surname);
        // ребенок пока "нового" возраста — 0?
        builder.setAge(0);
        // передаём адрес родителя
        if (this.address != null) {
            builder.setAddress(this.address);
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

    // equals, hashCode можно сгенерировать, если нужно
}
