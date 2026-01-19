package com.cdac.exception;

public class ResourceAlreadyExists extends RuntimeException {

	public ResourceAlreadyExists(String errMesg) {
      super(errMesg);
	}

}
