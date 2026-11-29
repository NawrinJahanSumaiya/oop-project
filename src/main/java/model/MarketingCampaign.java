package model;

import java.time.LocalDate;

public class MarketingCampaign {
    private int campaignId;
    private String campaignName;
    private String description;
    private String platform;
    private LocalDate startDate;
    private LocalDate endDate;
    private String status;

    public MarketingCampaign(int campaignId, String campaignName,
                             String description, String platform,
                             LocalDate startDate, LocalDate endDate,
                             String status) {
        this.campaignId = campaignId;
        this.campaignName = campaignName;
        this.description = description;
        this.platform = platform;
        this.startDate = startDate;
        this.endDate = endDate;
        this.status = status;
    }

    public int getCampaignId() {
        return campaignId;
    }

    public String getCampaignName() {
        return campaignName;
    }

    public String getDescription() {
        return description;
    }

    public String getPlatform() {
        return platform;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public String getStatus() {
        return status;
    }

    public void setCampaignName(String campaignName) {
        this.campaignName = campaignName;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setPlatform(String platform) {
        this.platform = platform;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public void setStatus(String status) {
        this.status = status;
    }

}
