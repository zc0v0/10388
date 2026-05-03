package com.ecommerce.roguelike.engine;

import com.ecommerce.roguelike.model.Card;
import com.ecommerce.roguelike.model.CardType;

import java.util.List;

/**
 * 连招系统
 * 处理卡牌连招逻辑
 * 
 * @author 电商运营游戏开发团队
 */
public class ComboSystem {

    /**
     * 检查选中的卡牌是否有连招
     * @param selectedCards 选中的卡牌列表
     * @return 连招结果
     */
    public ComboResult checkCombo(List<Card> selectedCards) {
        if (selectedCards.size() < 2) {
            return new ComboResult(false, "", "", 1.0, 1.0, 1.0);
        }

        // 检查A/B测试 + 高风险营销连招
        if (hasAbTestPlusMarketing(selectedCards)) {
            return new ComboResult(
                true,
                "科学营销连招",
                "先用A/B测试探测趋势，再用营销手段精准打击！效果提升50%，风险降低30%",
                1.5,  // 流量增益倍率
                1.5,  // 转化率倍率
                0.7   // 风险倍率（降低）
            );
        }

        // 检查极致主图 + 付费推广连招
        if (hasExtremeImagePlusPaid(selectedCards)) {
            return new ComboResult(
                true,
                "暴力截流连招",
                "极致主图配合付费推广，快速截流！流量暴增150%，但风险也大幅提升",
                2.5,  // 流量增益倍率
                1.0,  // 转化率倍率
                1.5   // 风险倍率（增加）
            );
        }

        // 检查优惠券 + 粉丝运营连招
        if (hasCouponPlusFanOperation(selectedCards)) {
            return new ComboResult(
                true,
                "私域转化连招",
                "优惠券配合粉丝运营，激活私域流量！转化率大幅提升100%",
                1.0,  // 流量增益倍率
                2.0,  // 转化率倍率
                0.8   // 风险倍率（降低）
            );
        }

        // 检查三卡连招（A/B测试 + SEO + 视觉营销）
        if (hasTripleCombo(selectedCards)) {
            return new ComboResult(
                true,
                "全域营销连招",
                "科学测试+SEO优化+视觉营销三位一体！全面提升店铺表现",
                2.0,  // 流量增益倍率
                1.8,  // 转化率倍率
                0.5   // 风险倍率（大幅降低）
            );
        }

        return new ComboResult(false, "", "", 1.0, 1.0, 1.0);
    }

    /**
     * 检查是否有A/B测试 + 高风险营销连招
     * A/B测试 + 视觉营销/SEO/直通车
     */
    private boolean hasAbTestPlusMarketing(List<Card> cards) {
        boolean hasAbTest = false;
        boolean hasMarketing = false;

        for (Card card : cards) {
            if (card.getType() == CardType.AB_TEST) {
                hasAbTest = true;
            } else if (card.getType() == CardType.VISUAL_MARKETING ||
                       card.getType() == CardType.SEO_KEYWORD ||
                       card.getType() == CardType.TRAIN) {
                hasMarketing = true;
            }
        }

        return hasAbTest && hasMarketing;
    }

    /**
     * 检查是否有极致主图 + 付费推广连招
     * 极致主图 + 直通车/直播
     */
    private boolean hasExtremeImagePlusPaid(List<Card> cards) {
        boolean hasExtremeImage = false;
        boolean hasPaidPromotion = false;

        for (Card card : cards) {
            if (card.getType() == CardType.EXTREME_MAIN_IMAGE) {
                hasExtremeImage = true;
            } else if (card.getType() == CardType.TRAIN ||
                       card.getType() == CardType.LIVE_STREAM) {
                hasPaidPromotion = true;
            }
        }

        return hasExtremeImage && hasPaidPromotion;
    }

    /**
     * 检查是否有优惠券 + 粉丝运营连招
     */
    private boolean hasCouponPlusFanOperation(List<Card> cards) {
        boolean hasCoupon = false;
        boolean hasFanOperation = false;

        for (Card card : cards) {
            if (card.getType() == CardType.COUPON) {
                hasCoupon = true;
            } else if (card.getType() == CardType.FAN_OPERATION) {
                hasFanOperation = true;
            }
        }

        return hasCoupon && hasFanOperation;
    }

    /**
     * 检查是否有三卡连招
     * A/B测试 + SEO + 视觉营销
     */
    private boolean hasTripleCombo(List<Card> cards) {
        boolean hasAbTest = false;
        boolean hasSEO = false;
        boolean hasVisualMarketing = false;

        for (Card card : cards) {
            if (card.getType() == CardType.AB_TEST) {
                hasAbTest = true;
            } else if (card.getType() == CardType.SEO_KEYWORD) {
                hasSEO = true;
            } else if (card.getType() == CardType.VISUAL_MARKETING) {
                hasVisualMarketing = true;
            }
        }

        return hasAbTest && hasSEO && hasVisualMarketing;
    }
}

/**
 * 连招结果类
 */
class ComboResult {
    private boolean isCombo;
    private String comboName;
    private String description;
    private double flowMultiplier;
    private double conversionMultiplier;
    private double riskMultiplier;

    public ComboResult(boolean isCombo, String comboName, String description,
                       double flowMultiplier, double conversionMultiplier, double riskMultiplier) {
        this.isCombo = isCombo;
        this.comboName = comboName;
        this.description = description;
        this.flowMultiplier = flowMultiplier;
        this.conversionMultiplier = conversionMultiplier;
        this.riskMultiplier = riskMultiplier;
    }

    public boolean isCombo() {
        return isCombo;
    }

    public String getComboName() {
        return comboName;
    }

    public String getDescription() {
        return description;
    }

    public double getFlowMultiplier() {
        return flowMultiplier;
    }

    public double getConversionMultiplier() {
        return conversionMultiplier;
    }

    public double getRiskMultiplier() {
        return riskMultiplier;
    }
}