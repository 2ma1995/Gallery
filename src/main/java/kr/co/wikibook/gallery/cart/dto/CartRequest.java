package kr.co.wikibook.gallery.cart.dto;

import kr.co.wikibook.gallery.cart.entity.Cart;
import lombok.Getter;

@Getter
public class CartRequest {
    private Integer itemId;

    //엔티티로 객체 변환
    public Cart toEntity(Integer memberId) {
        return new Cart(memberId, itemId);
    }
}
