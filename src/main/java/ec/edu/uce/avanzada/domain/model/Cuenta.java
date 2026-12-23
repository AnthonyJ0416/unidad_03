package ec.edu.uce.avanzada.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "cuentas")
public class Cuenta {
    // NO SE PROGRAMA UN VINCULO AL SER UNA ENTIDAD PADRE
       @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "cuen_id")
    private Integer id;
    @Column(name = "cuen_numero")
    private String numero;
    @Column(name = "cuen_cedula_titular")
    private String cedulaTitular;
    @Column(name = "cuen_saldo")
    private Double saldo;
    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public String getNumero() {
        return numero;
    }
    public void setNumero(String numero) {
        this.numero = numero;
    }
    public String getCedulaTitular() {
        return cedulaTitular;
    }
    public void setCedulaTitular(String cedulaTitular) {
        this.cedulaTitular = cedulaTitular;
    }
    public Double getSaldo() {
        return saldo;
    }
    public void setSaldo(Double saldo) {
        this.saldo = saldo;
    }
    @Override
    public String toString() {
        return "Cuenta [id=" + id + ", numero=" + numero + ", cedulaTitular=" + cedulaTitular + ", saldo=" + saldo
                + "]";
    }

    
   
}
