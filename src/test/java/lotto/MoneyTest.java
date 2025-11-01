package lotto;

import lotto.domain.Money;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class MoneyTest {

    @DisplayName("구입 금액이 1,000원 단위가 아니면 예외가 발생한다.")
    @Test
    void 구입_금액이_천원_단위가_아니면_예외가_발생한다() {
        assertThatThrownBy(() -> new Money(1500))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("구입 금액이 0원 이하면 예외가 발생한다.")
    @Test
    void 구입_금액이_0원_이하면_예외가_발생한다() {
        assertThatThrownBy(() -> new Money(0))
                .isInstanceOf(IllegalArgumentException.class);

        assertThatThrownBy(() -> new Money(-1000))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("구매 가능한 로또 수량을 계산한다.")
    @Test
    void 구매_가능한_로또_수량을_계산한다() {
        Money money = new Money(8000);
        assertThat(money.getLottoCount()).isEqualTo(8);
    }

    @DisplayName("금액을 반환한다.")
    @Test
    void 금액을_반환한다() {
        Money money = new Money(5000);
        assertThat(money.getAmount()).isEqualTo(5000);
    }
}
