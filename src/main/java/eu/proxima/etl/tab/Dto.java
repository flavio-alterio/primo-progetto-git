package eu.proxima.etl.tab;

import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.CollectionTable;
import jakarta.persistence.JoinColumn;

import java.time.Instant;
import java.util.List;

@Entity
@Table(name = "transactions")
public class Dto {

    @Id
    private String extId;

    @Column(name = "customer_id", nullable = false)
    private String customerId;

    @Column(name = "merchant_id", nullable = false)
    private String merchantId;
    
    @Column(name = "amount_minor", nullable = false)
    private int amountMinor;
    
    @Column(name = "currency", nullable = false)
    private String currency;
    
    @Column(name = "event_time", nullable = false)
    private String eventTime;



    @Column(nullable = false)
    private String status;

    @Column(nullable = false)
    private String channel;




    
//    "extId": "T-20250101-0001",
//    "customerId": "CUST-001",
//    "merchantId": "M-FOOD-01",
//    "amountMinor": 1299,
//    "currency": "EUR",
//    "eventTime": "2025-01-01T09:42:11Z",
//    "status": "APPROVED",
//    "channel": "POS",
//    "tags": [
//      "breakfast",
//      "promo" 
//    ]

    @ElementCollection
    @CollectionTable(name = "transaction_tags", joinColumns = @JoinColumn(name = "transaction_id"))
    @Column(name = "tag")
    private List<String> tags;
  
 
    public Dto(String extId, String customerId, String merchantId, int amountMinor, String currency, String eventTime,
		String status, String channel, List<String> tags) {
	this.extId = extId;
	this.customerId = customerId;
	this.merchantId = merchantId;
	this.amountMinor = amountMinor;
	this.currency = currency;
	this.eventTime = eventTime;
	this.status = status;
	this.channel = channel;
	this.tags = tags;
}
    
    public Dto() {}
	public String getExtId() { return extId; }
    public void setExtId(String extId) { this.extId = extId; }

    public String getCustomerId() { return customerId; }
    public void setCustomerId(String customerId) { this.customerId = customerId; }

    public String getMerchantId() { return merchantId; }
    public void setMerchantId(String merchantId) { this.merchantId = merchantId; }

    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getChannel() { return channel; }
    public void setChannel(String channel) { this.channel = channel; }

    public String getEventTime() { return eventTime; }
    public void setEventTime(String eventTime) { this.eventTime = eventTime; }

    public int getAmountMinor() { return amountMinor; }
    public void setAmountMinor(int amountMinor) { this.amountMinor = amountMinor; }

    public List<String> getTags() { return tags; }
    public void setTags(List<String> tags) { this.tags = tags; }

    @Override
    public String toString() {
        return "Dto [extId=" + extId + ", customerId=" + customerId + ", merchantId=" + merchantId
                + ", currency=" + currency + ", status=" + status + ", channel=" + channel
                + ", eventTime=" + eventTime + ", amountMinor=" + amountMinor
                + ", tags=" + tags + "]";
    }
}
