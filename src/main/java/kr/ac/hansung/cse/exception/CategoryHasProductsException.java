package kr.ac.hansung.cse.exception;

public class CategoryHasProductsException extends RuntimeException {

    public CategoryHasProductsException(String categoryName, long productCount) {
        super("'" + categoryName + "' 카테고리에 연결된 상품이 " + productCount + "개 있어 삭제할 수 없습니다.");
    }
}
