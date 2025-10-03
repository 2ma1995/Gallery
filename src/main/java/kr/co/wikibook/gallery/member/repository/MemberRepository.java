package kr.co.wikibook.gallery.member.repository;

import kr.co.wikibook.gallery.member.entity.Member;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface MemberRepository extends JpaRepository<Member, Integer> {
    // id와 pw로 회원 정보 조회
    Optional<Member> findByLoginIdAndLoginPw(String loginId, String loginPw);
    Optional<Member> findByLoginId(String loginId);

    String loginId(String loginId);
}
