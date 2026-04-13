package hh.backendkurssi.parrotapp.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import java.util.List;
import jakarta.persistence.CascadeType;;

@Entity
public class ParrotType {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)

    private Long typeId;
    private String typeName;

    @OneToMany(cascade = CascadeType.ALL, mappedBy = "type")
    @JsonIgnoreProperties("type")
    private List<Parrot> parrots;

    public ParrotType() {

    }

    public ParrotType(String typeName) {
        super();
        this.typeName = typeName;
    }

    public Long getTypeId() {
        return typeId;
    }

    public void setTypeId(Long typeId) {
        this.typeId = typeId;
    }

    public String getTypeName() {
        return typeName;
    }

    public void setTypeName(String typeName) {
        this.typeName = typeName;
    }

    public List<Parrot> getParrots() {
        return parrots;
    }

    public void setParrots(List<Parrot> parrots) {
        this.parrots = parrots;
    }

    @Override
    public String toString() {
        return "ParrotType [typeId=" + typeId + ", typeName=" + typeName + "]";
    }

}