package com.komaris.firstmod.item;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUtils;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.level.Level;

//飲み物を追加する場合は新たにクラスを作る必要がある。
public class RumItem extends Item{

    public RumItem(Properties pProperties) {
        super(pProperties);
    }

//    アイテムを使用する

    @Override
    public InteractionResultHolder<ItemStack> use(Level pLevel, Player pPlayer, InteractionHand pUsedHand) {
        return ItemUtils.startUsingInstantly(pLevel,pPlayer,pUsedHand);
    }
//    使用した後の処理(エフェクトの追加、インベントリのアイテムの消費)

    @Override
    public ItemStack finishUsingItem(ItemStack pStack, Level pLevel, LivingEntity pLivingEntity) {
//        エフェクトを追加
        pLivingEntity.addEffect(new MobEffectInstance(MobEffects.CONFUSION,100));
        pLivingEntity.addEffect(new MobEffectInstance(MobEffects.HEALTH_BOOST,1000,1));

        if(pLivingEntity instanceof Player player && !player.isCreative()){
            pStack.shrink(1);
//            使用者がプレイヤーかつ、クリエイティブモードではない場合、アイテムを１つ減らす
        }
        return pStack;
    }
//    アイテム使用にかかる時間の設定

    @Override
    public int getUseDuration(ItemStack pStack) {
        return 32;
    }

//アニメーションの設定

    @Override
    public UseAnim getUseAnimation(ItemStack pStack) {
        return UseAnim.DRINK;
    }
}
