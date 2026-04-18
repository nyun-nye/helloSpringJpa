// 카테고리 이름 중복 등록 방지 비즈니스 로직

package kr.ac.hansung.cse.exception;

public class DuplicateCategoryException extends RuntimeException {

    public DuplicateCategoryException(String name) {
        super("이미 존재하는 카테고리입니다: " + name);
    }
}
