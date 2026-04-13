package hh.backendkurssi.parrotapp.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

@Entity

public class Parrot {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long parrotId;

    public Long getParrotId() {
        return parrotId;
    }

    public void setParrotId(Long parrotId) {
        this.parrotId = parrotId;
    }

    @NotBlank(message = "Please enter a name")
    private String name;
    @PositiveOrZero(message = "Age must be 0 or more")
    @NotNull(message = "Please enter an age")
    private Integer age;

    @ManyToOne
    @JsonIgnoreProperties("parrots")
    @JoinColumn(name = "typeId")
    private ParrotType type;

    public Parrot() {
    }

    public Parrot(String name, int age, ParrotType type) {
        this.name = name;
        this.age = age;
        this.type = type;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public Integer getAge() {
        return age;
    }

    public ParrotType getType() {
        return type;
    }

    public void setType(ParrotType type) {
        this.type = type;
    }

    @Override
    public String toString() {
        return "Parrot [parrotId=" + parrotId + ", name=" + name + ", age=" + age + ", type=" + this.getType() + "]";
    }

}
