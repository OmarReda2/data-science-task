package com.myApp.logicService.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.myApp.logicService.dto.HouseSaleDto;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "house_sale")
@Getter
@Setter
public class HouseSale {



        public HouseSale(HouseSaleDto dto, String name, Double result) {
                this.name = name;
                this.result = result;
                this.bsmt_qual = dto.getBsmt_qual();
                this.exter_qual = dto.getExter_qual();
                this.kitchen_qual = dto.getKitchen_qual();
                this.ms_subclass = dto.getMs_subclass();
                this.neighborhood = dto.getNeighborhood();
                this.overall_qual = dto.getOverall_qual();
                this.garage_area = dto.getGarage_area();
                this.total_bsmt_sf = dto.getTotal_bsmt_sf();
                this.year_built = dto.getYear_built();
                this.year_remod_add = dto.getYear_remod_add();
        }

        public HouseSale() {
        }

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        @Column(name = "id")
        private Long id;

        @Column(name = "name")
        private String name;

        @Column(name = "result")
        private Double result;

        @Column(name = "create_dt")
        @CreationTimestamp
        private LocalDateTime createDt;


        // category_fields
        @Column(name="bsmt_qual")
        private String bsmt_qual;


        @Column(name="exter_qual")
        private String exter_qual;


        @Column(name="kitchen_qual")
        private String kitchen_qual;


        @Column(name="ms_subclass")
        private String ms_subclass;


        @Column(name="neighborhood")
        private String neighborhood;


        @Column(name="overall_qual")
        private String overall_qual;

        // numeric fields
        @Column(name="garage_area")
        private Double garage_area;


        @Column(name="total_bsmt_sf")
        private Double total_bsmt_sf;


        @Column(name="year_built")
        private Double year_built;


        @Column(name="year_remod_add")
        private Double year_remod_add;

        // relation
        @ManyToOne
        @JsonIgnore
        @JoinColumn(name = "user_id")
        private UserApp userApp;


        @Override
        public String toString() {
                return "HouseSale{" + "id=" + id + ", name='" + name + '\'' + ", result=" + result + ", createDt=" + createDt + ", bsmt_qual='" + bsmt_qual + '\'' + ", exter_qual='" + exter_qual + '\'' + ", kitchen_qual='" + kitchen_qual + '\'' + ", ms_subclass='" + ms_subclass + '\'' + ", neighborhood='" + neighborhood + '\'' + ", overall_qual='" + overall_qual + '\'' + ", garage_area=" + garage_area + ", total_bsmt_sf=" + total_bsmt_sf + ", year_built=" + year_built + ", year_remod_add=" + year_remod_add + ", userApp=" + userApp + '}';
        }
}
