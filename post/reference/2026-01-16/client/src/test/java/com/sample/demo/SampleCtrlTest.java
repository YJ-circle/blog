package com.sample.demo;

import static org.junit.jupiter.api.Assertions.*;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class SampleCtrlTest {
	private SampleCtrl sampleCtrl = new SampleCtrl();


	@Test
	void hello() {
		sampleCtrl.hello();
		System.out.println("success");
	}

	@Test
	void helloFail(){
		Assertions.assertThatThrownBy(()-> sampleCtrl.hello()).isInstanceOf(NoSuchMethodError.class);
		System.out.println("success");
	}

	@Test
	void hello2(){
		sampleCtrl.hello2();
		System.out.println("success");
	}
}