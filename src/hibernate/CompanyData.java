package hibernate;

import java.util.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name = "company_data")
public class CompanyData {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @Column(name = "logo", nullable = false)
    private String logo;

    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @Column(name = "about", nullable = false)
    private String about;

    @Column(name = "tax_number", nullable = false, length = 45)
    private String tax_number;

    @Column(name = "building_number", nullable = false, length = 45)
    private String building_number;

    @Column(name = "email", nullable = false, length = 100)
    private String email;

    @Column(name = "mobile_number_1", nullable = false, length = 10)
    private String mobile_number_1;

    @Column(name = "mobile_number_2", nullable = false, length = 10)
    private String mobile_number_2;

    @Column(name = "created_at", nullable = false)
    private Date created_at;

    @Column(name = "updated_at", nullable = false)
    private Date updated_at;

    @ManyToOne
    @JoinColumn(name = "address_id", nullable = false)
    private Address address_id;

    @ManyToOne
    @JoinColumn(name = "system_language_id", nullable = false)
    private SystemLanguage language_id;
    
    @ManyToOne
    @JoinColumn(name = "br_and_qr_code_type_id", nullable = false)
    private BrAndQrTypes barAndQrType_id;

    public CompanyData() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getLogo() {
        return logo;
    }

    public void setLogo(String logo) {
        this.logo = logo;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getTax_number() {
        return tax_number;
    }

    public void setTax_number(String tax_number) {
        this.tax_number = tax_number;
    }

    public String getBuilding_number() {
        return building_number;
    }

    public void setBuilding_number(String building_number) {
        this.building_number = building_number;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMobile_number_1() {
        return mobile_number_1;
    }

    public void setMobile_number_1(String mobile_number_1) {
        this.mobile_number_1 = mobile_number_1;
    }

    public String getMobile_number_2() {
        return mobile_number_2;
    }

    public void setMobile_number_2(String mobile_number_2) {
        this.mobile_number_2 = mobile_number_2;
    }

    public Date getCreated_at() {
        return created_at;
    }

    public void setCreated_at(Date created_at) {
        this.created_at = created_at;
    }

    public Date getUpdated_at() {
        return updated_at;
    }

    public void setUpdated_at(Date updated_at) {
        this.updated_at = updated_at;
    }

    public Address getAddress_id() {
        return address_id;
    }

    public void setAddress_id(Address address_id) {
        this.address_id = address_id;
    }

    public String getAbout() {
        return about;
    }

    public void setAbout(String about) {
        this.about = about;
    }

    public SystemLanguage getLanguage_id() {
        return language_id;
    }

    public void setLanguage_id(SystemLanguage language_id) {
        this.language_id = language_id;
    }

    public BrAndQrTypes getBarAndQrType_id() {
        return barAndQrType_id;
    }

    public void setBarAndQrType_id(BrAndQrTypes barAndQrType_id) {
        this.barAndQrType_id = barAndQrType_id;
    }

}
