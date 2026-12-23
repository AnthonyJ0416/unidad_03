package ec.edu.uce.avanzada.domain.model;

import java.time.LocalDate;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;

import jakarta.persistence.Table;

@Entity
@Table(name = "tarjetas")
public class TarjetaDebito {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "tar_id")
    private Integer id;
    @Column(name = "tar_numero")
    private String numero;
    @Column(name = "tar_fecha_vencimiento")
    private LocalDate fechaVencimiento;
    @Column(name = "tar_codigo_seguridad")
    private String codigoSeguridad;

    @OneToOne(cascade = CascadeType.MERGE) // cada vez que persista un pasaporte en cadscada perssite la persona
    @JoinColumn(name = "tar_id_cuenta")
    private Cuenta cuenta;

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

    public LocalDate getFechaVencimiento() {
        return fechaVencimiento;
    }

    public void setFechaVencimiento(LocalDate fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
    }

    public String getCodigoSeguridad() {
        return codigoSeguridad;
    }

    public void setCodigoSeguridad(String codigoSeguridad) {
        this.codigoSeguridad = codigoSeguridad;
    }

    public Cuenta getCuenta() {
        return cuenta;
    }

    public void setCuenta(Cuenta cuenta) {
        this.cuenta = cuenta;
    }

    @Override
    public String toString() {
        return "TarjetaDebito [id=" + id + ", numero=" + numero + ", fechaVencimiento=" + fechaVencimiento
                + ", codigoSeguridad=" + codigoSeguridad + ", cuenta=" + cuenta + "]";
    }
    
    

}
