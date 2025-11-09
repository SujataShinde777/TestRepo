package com.currencyconversion.beans;

import java.math.BigDecimal;

public class CurrencyConversion {

	    private Long id;
		
		private String to;

		private String from;

		private BigDecimal conversionMultiple;
		
		private BigDecimal quantity;
		
		private BigDecimal totalConversion;
		
		private String env;

		public CurrencyConversion() {
			super();
		}

		public CurrencyConversion(Long id, String to, String from, BigDecimal conversionMultiple, BigDecimal quantity,
				BigDecimal totalConversion, String env) {
			super();
			this.id = id;
			this.to = to;
			this.from = from;
			this.conversionMultiple = conversionMultiple;
			this.quantity = quantity;
			this.totalConversion = totalConversion;
			this.env = env;
		}

		public Long getId() {
			return id;
		}

		public void setId(Long id) {
			this.id = id;
		}

		public String getTo() {
			return to;
		}

		public void setTo(String to) {
			this.to = to;
		}

		public String getFrom() {
			return from;
		}

		public void setFrom(String from) {
			this.from = from;
		}

		public BigDecimal getConversionMultiple() {
			return conversionMultiple;
		}

		public void setConversionMultiple(BigDecimal conversionMultiple) {
			this.conversionMultiple = conversionMultiple;
		}

		public BigDecimal getQuantity() {
			return quantity;
		}

		public void setQuantity(BigDecimal quantity) {
			this.quantity = quantity;
		}

		public BigDecimal getTotalConversion() {
			return totalConversion;
		}

		public void setTotalConversion(BigDecimal totalConversion) {
			this.totalConversion = totalConversion;
		}

		public String getEnv() {
			return env;
		}

		public void setEnv(String env) {
			this.env = env;
		}

		@Override
		public String toString() {
			return "CurrencyConversion [id=" + id + ", to=" + to + ", from=" + from + ", conversionMultiple="
					+ conversionMultiple + ", quantity=" + quantity + ", totalConversion=" + totalConversion + ", env="
					+ env + "]";
		}
		
		
	
}
