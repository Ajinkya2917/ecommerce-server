package com.org.ecommerce.entity;

public class PaymentDetails {

	private String paymentMethod;
	private String status;
	private String paymentId;
	private String razorPaymentLink;
	private String razorPaymentLinkReferenceId;
	private String razorPaymentLinkStatus;
	private String razorPaymentId;

	public PaymentDetails() {
		// TODO Auto-generated constructor stub
	}

	public PaymentDetails(String paymentMethod, String status, String paymentId, String razorPaymentLink,
			String razorPaymentLinkReferenceId, String razorPaymentLinkStatus, String razorPaymentId) {
		super();
		this.paymentMethod = paymentMethod;
		this.status = status;
		this.paymentId = paymentId;
		this.razorPaymentLink = razorPaymentLink;
		this.razorPaymentLinkReferenceId = razorPaymentLinkReferenceId;
		this.razorPaymentLinkStatus = razorPaymentLinkStatus;
		this.razorPaymentId = razorPaymentId;
	}

	public String getPaymentMethod() {
		return paymentMethod;
	}

	public void setPaymentMethod(String paymentMethod) {
		this.paymentMethod = paymentMethod;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getPaymentId() {
		return paymentId;
	}

	public void setPaymentId(String paymentId) {
		this.paymentId = paymentId;
	}

	public String getRazorPaymentLink() {
		return razorPaymentLink;
	}

	public void setRazorPaymentLink(String razorPaymentLink) {
		this.razorPaymentLink = razorPaymentLink;
	}

	public String getRazorPaymentLinkReferenceId() {
		return razorPaymentLinkReferenceId;
	}

	public void setRazorPaymentLinkReferenceId(String razorPaymentLinkReferenceId) {
		this.razorPaymentLinkReferenceId = razorPaymentLinkReferenceId;
	}

	public String getRazorPaymentLinkStatus() {
		return razorPaymentLinkStatus;
	}

	public void setRazorPaymentLinkStatus(String razorPaymentLinkStatus) {
		this.razorPaymentLinkStatus = razorPaymentLinkStatus;
	}

	public String getRazorPaymentId() {
		return razorPaymentId;
	}

	public void setRazorPaymentId(String razorPaymentId) {
		this.razorPaymentId = razorPaymentId;
	}

}
