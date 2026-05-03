package com.ecommerce.roguelike.engine;

import com.ecommerce.roguelike.model.Card;
import com.ecommerce.roguelike.model.CardType;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * 卡牌工厂类
 * 用于生成游戏中的各种卡牌
 * 
 * @author 电商运营游戏开发团队
 */
public class CardFactory {
    private Random random;
    private int cardIdCounter;

    /**
     * 构造函数
     */
    public CardFactory() {
        this.random = new Random();
        this.cardIdCounter = 0;
    }

    /**
     * 生成唯一的卡牌ID
     * @return 卡牌ID
     */
    private String generateCardId() {
        return "card_" + (++cardIdCounter);
    }

    /**
     * 生成视觉营销素材卡牌
     * @param quality 质量等级（1-5）
     * @return 卡牌对象
     */
    public Card createVisualMarketingCard(int quality) {
        String[] names = {
            "精美主图设计", "品牌视频广告", "限时秒杀Banner",
            "明星同款海报", "网红推荐素材", "节日营销素材"
        };
        
        String[] descriptions = {
            "通过精美的视觉设计吸引用户点击",
            "品牌视频广告，提升品牌形象",
            "限时秒杀活动，吸引用户立即下单",
            "明星同款产品，利用明星效应",
            "网红推荐素材，利用KOL影响力",
            "节日营销素材，把握营销时机"
        };
        
        int baseFlowGain = 50 + quality * 20;
        int baseConversionBoost = 2 + quality;
        int baseRiskLevel = 10 + quality * 5;
        int baseCost = 1 + quality / 2;
        
        int index = random.nextInt(names.length);
        Card card = new Card(
            generateCardId(),
            names[index],
            descriptions[index],
            CardType.VISUAL_MARKETING,
            baseCost,
            baseFlowGain,
            baseConversionBoost,
            baseRiskLevel
        );
        
        return card;
    }

    /**
     * 生成SEO关键词卡牌
     * @param quality 质量等级（1-5）
     * @return 卡牌对象
     */
    public Card createSEOKeywordCard(int quality) {
        String[] names = {
            "核心关键词优化", "长尾关键词布局", "标题SEO优化",
            "详情页关键词", "搜索词分析", "竞品关键词分析"
        };
        
        String[] descriptions = {
            "优化核心关键词，提高搜索排名",
            "布局长尾关键词，获取精准流量",
            "优化产品标题，提高搜索权重",
            "在详情页合理布局关键词",
            "分析搜索热词，调整关键词策略",
            "分析竞品关键词，寻找突破点"
        };
        
        int baseFlowGain = 30 + quality * 15;
        int baseConversionBoost = 1 + quality;
        int baseRiskLevel = 5 + quality * 3;
        int baseCost = 1 + quality / 2;
        
        int index = random.nextInt(names.length);
        Card card = new Card(
            generateCardId(),
            names[index],
            descriptions[index],
            CardType.SEO_KEYWORD,
            baseCost,
            baseFlowGain,
            baseConversionBoost,
            baseRiskLevel
        );
        
        return card;
    }

    /**
     * 生成A/B测试卡牌
     * @param quality 质量等级（1-5）
     * @return 卡牌对象
     */
    public Card createABTestCard(int quality) {
        String[] names = {
            "主图A/B测试", "价格A/B测试", "标题A/B测试",
            "详情页A/B测试", "促销方式测试", "投放时段测试"
        };
        
        String[] descriptions = {
            "测试不同主图的点击率效果",
            "测试不同定价策略的转化效果",
            "测试不同标题的搜索效果",
            "测试不同详情页的转化效果",
            "测试不同促销方式的吸引力",
            "测试不同投放时段的流量效果"
        };
        
        int baseFlowGain = 10 + quality * 10;
        int baseConversionBoost = 0;
        int baseRiskLevel = 0;
        int baseCost = 1 + quality / 2;
        
        int index = random.nextInt(names.length);
        Card card = new Card(
            generateCardId(),
            names[index],
            descriptions[index],
            CardType.AB_TEST,
            baseCost,
            baseFlowGain,
            baseConversionBoost,
            baseRiskLevel
        );
        
        return card;
    }

    /**
     * 生成极致主图卡牌
     * @param quality 质量等级（1-5）
     * @return 卡牌对象
     */
    public Card createExtremeMainImageCard(int quality) {
        String[] names = {
            "极致夸张主图", "极限价格展示", "极端对比图",
            "超低价策略", "夸大宣传素材", "擦边球营销"
        };
        
        String[] descriptions = {
            "用极度夸张的视觉效果吸引点击，但风险极高",
            "展示极限低价，快速截流但容易被平台检测",
            "使用极端对比图，冲击用户视觉",
            "超低价策略，短时间内获取大量流量",
            "夸大宣传素材，高风险高回报",
            "走在规则边缘，可能引发平台处罚"
        };
        
        int baseFlowGain = 150 + quality * 50;
        int baseConversionBoost = 3 + quality * 2;
        int baseRiskLevel = 40 + quality * 15;
        int baseCost = 1 + quality / 2;
        
        int index = random.nextInt(names.length);
        Card card = new Card(
            generateCardId(),
            names[index],
            descriptions[index],
            CardType.EXTREME_MAIN_IMAGE,
            baseCost,
            baseFlowGain,
            baseConversionBoost,
            baseRiskLevel
        );
        
        return card;
    }

    /**
     * 生成直通车卡牌
     * @param quality 质量等级（1-5）
     * @return 卡牌对象
     */
    public Card createTrainCard(int quality) {
        String[] names = {
            "精准关键词投放", "广泛匹配推广", "定向投放广告",
            "竞品定向推广", "兴趣标签投放", "智能投放计划"
        };
        
        String[] descriptions = {
            "精准投放核心关键词，获取高质量流量",
            "广泛匹配关键词，获取更多流量",
            "定向投放给特定用户群体",
            "定向投放给竞品用户",
            "根据用户兴趣标签投放",
            "智能投放计划，平台自动优化"
        };
        
        int baseFlowGain = 80 + quality * 30;
        int baseConversionBoost = 2 + quality;
        int baseRiskLevel = 5 + quality * 5;
        int baseCost = 2 + quality / 2;
        
        int index = random.nextInt(names.length);
        Card card = new Card(
            generateCardId(),
            names[index],
            descriptions[index],
            CardType.TRAIN,
            baseCost,
            baseFlowGain,
            baseConversionBoost,
            baseRiskLevel
        );
        
        return card;
    }

    /**
     * 生成直播带货卡牌
     * @param quality 质量等级（1-5）
     * @return 卡牌对象
     */
    public Card createLiveStreamCard(int quality) {
        String[] names = {
            "达人直播带货", "店铺自播", "限时直播秒杀",
            "明星直播专场", "直播送福利", "连麦PK带货"
        };
        
        String[] descriptions = {
            "邀请达人进行直播带货",
            "店铺自己进行直播",
            "在直播间进行限时秒杀",
            "邀请明星进行直播专场",
            "直播过程中送出福利",
            "与其他主播连麦PK带货"
        };
        
        int baseFlowGain = 100 + quality * 40;
        int baseConversionBoost = 4 + quality;
        int baseRiskLevel = 15 + quality * 5;
        int baseCost = 2 + quality / 2;
        
        int index = random.nextInt(names.length);
        Card card = new Card(
            generateCardId(),
            names[index],
            descriptions[index],
            CardType.LIVE_STREAM,
            baseCost,
            baseFlowGain,
            baseConversionBoost,
            baseRiskLevel
        );
        
        return card;
    }

    /**
     * 生成优惠券卡牌
     * @param quality 质量等级（1-5）
     * @return 卡牌对象
     */
    public Card createCouponCard(int quality) {
        String[] names = {
            "大额优惠券", "限时满减券", "新人专享券",
            "会员专享券", "店铺满减券", "平台优惠券"
        };
        
        String[] descriptions = {
            "发放大额优惠券，吸引用户下单",
            "限时满减优惠券，刺激消费",
            "新人专享优惠券，拉新获客",
            "会员专享优惠券，提升复购",
            "店铺满减优惠券，提高客单价",
            "平台优惠券，享受平台补贴"
        };
        
        int baseFlowGain = 40 + quality * 20;
        int baseConversionBoost = 5 + quality * 2;
        int baseRiskLevel = 5 + quality * 3;
        int baseCost = 1 + quality / 2;
        
        int index = random.nextInt(names.length);
        Card card = new Card(
            generateCardId(),
            names[index],
            descriptions[index],
            CardType.COUPON,
            baseCost,
            baseFlowGain,
            baseConversionBoost,
            baseRiskLevel
        );
        
        return card;
    }

    /**
     * 生成粉丝运营卡牌
     * @param quality 质量等级（1-5）
     * @return 卡牌对象
     */
    public Card createFanOperationCard(int quality) {
        String[] names = {
            "粉丝专享价", "粉丝群运营", "粉丝抽奖活动",
            "会员积分体系", "粉丝专属内容", "粉丝分层运营"
        };
        
        String[] descriptions = {
            "设置粉丝专享价格，提升粉丝粘性",
            "运营粉丝群，维护客户关系",
            "进行粉丝抽奖活动，活跃粉丝",
            "建立会员积分体系，提升复购",
            "为粉丝提供专属内容",
            "对粉丝进行分层运营，精准营销"
        };
        
        int baseFlowGain = 30 + quality * 15;
        int baseConversionBoost = 3 + quality;
        int baseRiskLevel = 0;
        int baseCost = 1 + quality / 2;
        
        int index = random.nextInt(names.length);
        Card card = new Card(
            generateCardId(),
            names[index],
            descriptions[index],
            CardType.FAN_OPERATION,
            baseCost,
            baseFlowGain,
            baseConversionBoost,
            baseRiskLevel
        );
        
        return card;
    }
    
    /**
     * 生成能量恢复卡牌
     * @param quality 质量等级（1-5）
     * @return 卡牌对象
     */
    public Card createEnergyBoostCard(int quality) {
        String[] names = {
            "能量饮料", "时间管理", "高效运营",
            "灵感爆发", "状态极佳", "黄金时段"
        };
        
        String[] descriptions = {
            "恢复能量，让你有更多操作空间",
            "高效时间管理，增加可用能量",
            "运营效率提升，获得额外能量",
            "灵感突发，超额能量储备",
            "状态极佳，可以打出更多卡牌",
            "抓住黄金时段，能量翻倍"
        };
        
        // 能量恢复：根据质量恢复2-6点能量，可以超过上限
        int energyGain = 2 + quality;
        int baseCost = 0; // 0消耗
        
        int index = random.nextInt(names.length);
        Card card = new Card(
            generateCardId(),
            names[index],
            descriptions[index],
            CardType.ENERGY_BOOST,
            baseCost,
            energyGain
        );
        
        return card;
    }

    /**
     * 生成随机卡牌
     * @param minQuality 最低质量等级（1-5）
     * @param maxQuality 最高质量等级（1-5）
     * @return 随机卡牌对象
     */
    public Card createRandomCard(int minQuality, int maxQuality) {
        int quality = random.nextInt(maxQuality - minQuality + 1) + minQuality;
        
        CardType[] types = CardType.values();
        CardType randomType = types[random.nextInt(types.length)];
        
        switch (randomType) {
            case VISUAL_MARKETING:
                return createVisualMarketingCard(quality);
            case SEO_KEYWORD:
                return createSEOKeywordCard(quality);
            case AB_TEST:
                return createABTestCard(quality);
            case EXTREME_MAIN_IMAGE:
                return createExtremeMainImageCard(quality);
            case TRAIN:
                return createTrainCard(quality);
            case LIVE_STREAM:
                return createLiveStreamCard(quality);
            case COUPON:
                return createCouponCard(quality);
            case FAN_OPERATION:
                return createFanOperationCard(quality);
            case ENERGY_BOOST:
                return createEnergyBoostCard(quality);
            default:
                return createVisualMarketingCard(quality);
        }
    }

    /**
     * 生成初始手牌
     * @return 初始手牌列表
     */
    public List<Card> createInitialHand() {
        List<Card> hand = new ArrayList<>();
        
        // 初始手牌包含：
        // 1张视觉营销卡牌
        hand.add(createVisualMarketingCard(2));
        // 1张SEO关键词卡牌
        hand.add(createSEOKeywordCard(2));
        // 1张A/B测试卡牌
        hand.add(createABTestCard(2));
        // 1张直通车卡牌
        hand.add(createTrainCard(2));
        // 1张粉丝运营卡牌
        hand.add(createFanOperationCard(2));
        // 1张能量恢复卡牌（0消耗，加能量）
        hand.add(createEnergyBoostCard(2));
        
        return hand;
    }

    /**
     * 设置卡牌连招
     * 定义哪些卡牌可以形成连招
     * @param cards 卡牌列表
     */
    public void setupCombos(List<Card> cards) {
        // 连招规则：
        // 1. A/B测试 + 视觉营销/SEO/直通车 = 效果提升50%
        // 2. 极致主图 + 直通车/直播 = 风险降低但流量暴增
        // 3. 优惠券 + 粉丝运营 = 转化率大幅提升
        
        for (Card card : cards) {
            switch (card.getType()) {
                case AB_TEST:
                    // A/B测试可以和视觉营销、SEO、直通车形成连招
                    for (Card otherCard : cards) {
                        if (otherCard.getType() == CardType.VISUAL_MARKETING ||
                            otherCard.getType() == CardType.SEO_KEYWORD ||
                            otherCard.getType() == CardType.TRAIN) {
                            card.addComboCard(otherCard.getId());
                            otherCard.addComboCard(card.getId());
                        }
                    }
                    break;
                    
                case EXTREME_MAIN_IMAGE:
                    // 极致主图可以和直通车、直播形成连招
                    for (Card otherCard : cards) {
                        if (otherCard.getType() == CardType.TRAIN ||
                            otherCard.getType() == CardType.LIVE_STREAM) {
                            card.addComboCard(otherCard.getId());
                            otherCard.addComboCard(card.getId());
                        }
                    }
                    break;
                    
                case COUPON:
                    // 优惠券可以和粉丝运营形成连招
                    for (Card otherCard : cards) {
                        if (otherCard.getType() == CardType.FAN_OPERATION) {
                            card.addComboCard(otherCard.getId());
                            otherCard.addComboCard(card.getId());
                        }
                    }
                    break;
            }
        }
    }
}