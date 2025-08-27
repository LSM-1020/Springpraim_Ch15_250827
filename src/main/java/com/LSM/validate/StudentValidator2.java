package com.LSM.validate;

import org.springframework.validation.Errors;
import org.springframework.validation.ValidationUtils;
import org.springframework.validation.Validator;

public class StudentValidator2 implements Validator {

	@Override
	public boolean supports(Class<?> clazz) { //검증할 객체 (studentDto)의 클래스 타입 정보
		// TODO Auto-generated method stub
		return StudentDto.class.isAssignableFrom(clazz);
	}

	@Override
	public void validate(Object target, Errors errors) {
		// TODO Auto-generated method stub
		 StudentDto studentDto =(StudentDto) target;
		 
		 String id = studentDto.getId();
		 String pw = studentDto.getPw();
		 int age = studentDto.getAge();
		 
		 
		 if(id.strip().isEmpty() || id==null) { //참이면 에러발생
			 System.out.println("에러가 발생된 아이디:"+id);
			 errors.rejectValue("id", "trouble001"); //"에러가 발생한 필드이름", 에러코드(메세지)
			 
		 }
//		 if(pw.strip().isEmpty() || pw==null) { //참이면 에러발생
//			 System.out.println("에러가 발생된 비밀번호:"+pw);
//			 errors.rejectValue("pw", "trouble002"); //"에러가 발생한 필드이름", 에러코드(메세지)
//			 
//		 }
		 ValidationUtils.rejectIfEmptyOrWhitespace(errors, "pw", "비밀번호가 공란입니다");
		 if(age>19 || age<0) { //19세를 넘으면 에러발생
			 System.out.println("에러가 발생된 나이:"+id);
			 errors.rejectValue("age", "trouble003"); //"에러가 발생한 필드이름", 에러코드(메세지)
			 
		 }
		 
		 
	}

}
