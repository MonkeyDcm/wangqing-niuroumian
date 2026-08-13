package com.delightadd;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.fabricmc.fabric.api.loot.v3.LootTableSource;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.item.JukeboxSong;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;
import net.minecraft.world.item.consume_effects.ClearAllStatusEffectsConsumeEffect;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;

public class BeefNoodlesMod implements ModInitializer {
    public static final String MOD_ID = "delightadd";
    public static final Identifier NOODLES_ID = Identifier.fromNamespaceAndPath(MOD_ID, "obsessed_beef_noodles");
    public static final Identifier DISC_ID = Identifier.fromNamespaceAndPath(MOD_ID, "obsessed_beef_noodles_disc");
    private static final ResourceKey<MobEffect> COMFORT_KEY = ResourceKey.create(Registries.MOB_EFFECT,
            Identifier.fromNamespaceAndPath("farmersdelight", "comfort"));

    @Override
    public void onInitialize() {
        // 注册唱片音效事件（注册表条目，sounds.json 只负责音频文件映射）
        Registry.register(BuiltInRegistries.SOUND_EVENT,
                Identifier.fromNamespaceAndPath(MOD_ID, "music_disc.obsessed_beef_noodles"),
                SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath(MOD_ID, "music_disc.obsessed_beef_noodles")));

        // ===== 忘情牛肉面：清空所有效果（忘情）+ 抚慰 III =====
        // 食物组件直接设置；CONSUMABLE 延迟构建（等注册表加载完再解析 farmersdelight:comfort，
        // 否则 delightadd 按字母序先于 farmersdelight 初始化时查不到效果）
        FoodProperties food = new FoodProperties.Builder()
                .nutrition(10)
                .saturationModifier(1.28f)
                .build();
        Item noodles = new Item(new Item.Properties()
                .setId(ResourceKey.create(Registries.ITEM, NOODLES_ID))
                .component(DataComponents.FOOD, food)
                .delayedComponent(DataComponents.CONSUMABLE, provider -> {
                    Holder<MobEffect> comfort = provider.lookupOrThrow(Registries.MOB_EFFECT)
                            .getOrThrow(COMFORT_KEY);
                    return Consumable.builder()
                            .consumeSeconds(1.6f)
                            .animation(ItemUseAnimation.EAT)
                            .sound(SoundEvents.GENERIC_EAT)
                            .hasConsumeParticles(true)
                            .onConsume(ClearAllStatusEffectsConsumeEffect.INSTANCE)
                            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(comfort, 4800, 2)))
                            .build();
                }));
        Registry.register(BuiltInRegistries.ITEM, NOODLES_ID, noodles);

        // ===== 忘情牛肉面唱片 =====
        ResourceKey<JukeboxSong> songKey = ResourceKey.create(Registries.JUKEBOX_SONG,
                Identifier.fromNamespaceAndPath(MOD_ID, "obsessed_beef_noodles"));
        Item disc = new Item(new Item.Properties()
                .setId(ResourceKey.create(Registries.ITEM, DISC_ID))
                .stacksTo(1).rarity(Rarity.RARE).jukeboxPlayable(songKey));
        Registry.register(BuiltInRegistries.ITEM, DISC_ID, disc);

        // ===== 加入农夫乐事创造标签 =====
        CreativeModeTabEvents.modifyOutputEvent(ResourceKey.create(
                Registries.CREATIVE_MODE_TAB, Identifier.fromNamespaceAndPath("farmersdelight", "farmersdelight")))
                .register(output -> {
                    output.accept(noodles);
                    output.accept(disc);
                });

        // ===== 宝箱开出唱片 =====
        LootTableEvents.MODIFY.register((key, builder, source, registries) -> {
            if (source == LootTableSource.VANILLA && key.identifier().getPath().startsWith("chests/")) {
                builder.withPool(LootPool.lootPool()
                        .setRolls(ConstantValue.exactly(0.1f))
                        .add(LootItem.lootTableItem(disc).setWeight(2)));
            }
        });
    }
}
