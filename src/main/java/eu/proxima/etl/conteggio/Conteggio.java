package eu.proxima.etl.conteggio;

import java.util.Date;

public class Conteggio {
	private String merchantId;
	private Date date;
	private Long conteggio;
	private Long sommaImp;
	public Conteggio(String merchantId, Date date, Long conteggio, Long sommaImp) {
		super();
		this.merchantId = merchantId;
		this.date = date;
		this.conteggio = conteggio;
		this.sommaImp = sommaImp;
	}
	public Conteggio() {
		super();
	}
	public String getMerchantId() {
		return merchantId;
	}
	public void setMerchantId(String merchantId) {
		this.merchantId = merchantId;
	}
	public Date getDate() {
		return date;
	}
	public void setDate(Date date) {
		this.date = date;
	}
	public Long getConteggio() {
		return conteggio;
	}
	public void setConteggio(Long conteggio) {
		this.conteggio = conteggio;
	}
	public Long getSommaImp() {
		return sommaImp;
	}
	public void setSommaImp(Long sommaImp) {
		this.sommaImp = sommaImp;
	}
	@Override
	public String toString() {
		return "Conteggio [merchantId=" + merchantId + ", date=" + date + ", conteggio=" + conteggio + ", sommaImp="
				+ sommaImp + "]";
	}
	
}
