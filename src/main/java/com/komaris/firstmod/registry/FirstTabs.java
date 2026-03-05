package com.komaris.firstmod.registry;

import com.komaris.firstmod.FirstMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegisterEvent;
import net.minecraftforge.registries.RegistryObject;

import static com.electronwill.nightconfig.core.io.IndentStyle.TABS;
import static net.minecraft.core.registries.Registries.*;

public class FirstTabs {
    public static final DeferredRegister<CreativeModeTab> TABS =
    DeferredRegister.create(Registries.CREATIVE_MODE_TAB,FirstMod.MOD_ID);
//    タブを作成

    public static final RegistryObject<CreativeModeTab> First_TAB =
        TABS.register("first_tab",()->CreativeModeTab.builder()
//👇ここからbuildまでの間で要素を書く
        .title(Component.translatable("creativetabs.first_tab"))
//Component.translatableは言語ファイルを参照するという意味
        .icon(FirstItems.SALT.get()::getDefaultInstance)
        .displayItems((pParameters, pOutput) -> {
            pOutput.accept(FirstItems.SALT.get());
            pOutput.accept(FirstItems.BUTTER.get());
            pOutput.accept(FirstItems.BUTTERED_POTATO.get());
            pOutput.accept(FirstItems.RUM.get());
            pOutput.accept(FirstItems.TEST.get());})
                .withSearchBar()
//他にも背景の画像や、タブの色、選択されたときの色も設定できる。
        .build());

    public static void register(IEventBus eventBus){
        TABS.register(eventBus);
    }
}
//タブもレジストリを作って登録するよ
//(レジストリはゲーム内要素を管理する台帳)