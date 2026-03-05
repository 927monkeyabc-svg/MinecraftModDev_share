package com.komaris.firstmod.registry;

import com.komaris.firstmod.FirstMod;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class FirstBlocks {
    //この中にレジストリとブロックを作る
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, FirstMod.MOD_ID);
    //ブロックを作成＆レジストリに登録
    public static final RegistryObject<Block> SALT_BLOCK =
            BLOCKS.register("salt_block",
                    () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.COAL_BLOCK).sound(SoundType.AMETHYST)));
            //BlockBehaviourでは既存のブロックの設定(効果音や壊しやすさなど)をコピーしている
    //効果音だけ変えたい場合はofFullCopyの閉じカッコの後ろに.sound()をつける

    //イベントバスに登録
    public static void register(IEventBus eventBus){
        BLOCKS.register(eventBus);
    }
}
