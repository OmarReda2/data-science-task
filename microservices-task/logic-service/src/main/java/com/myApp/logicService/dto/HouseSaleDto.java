package com.myApp.logicService.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class HouseSaleDto {
    private String bsmt_qual;
    private String exter_qual;
    private String kitchen_qual;
    private String ms_subclass;
    private String neighborhood;
    private String overall_qual;
    private Double garage_area;
    private Double total_bsmt_sf;
    private Double year_built;
    private Double year_remod_add;



    public String getBsmt_qual() {
        return bsmt_qual;
    }

    public String getExter_qual() {
        return exter_qual;
    }

    public String getKitchen_qual() {
        return kitchen_qual;
    }

    public String getMs_subclass() {
        return ms_subclass;
    }

    public String getNeighborhood() {
        return neighborhood;
    }

    public String getOverall_qual() {
        return overall_qual;
    }

    public Double getGarage_area() {
        return garage_area;
    }

    public Double getTotal_bsmt_sf() {
        return total_bsmt_sf;
    }

    public Double getYear_built() {
        return year_built;
    }

    public Double getYear_remod_add() {
        return year_remod_add;
    }
}
