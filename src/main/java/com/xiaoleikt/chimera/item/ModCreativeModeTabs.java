package com.xiaoleikt.chimera.item;

import com.xiaoleikt.chimera.Chimera;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Chimera.MOD_ID);

    public static final Supplier<CreativeModeTab> Chimera_TAB =
            CREATIVE_MODE_TABS.register("chimera_tab", () -> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(Moditems.Iron_Sword.get()))
                    .title(Component.translatable("itemGroup.chimera_tab"))
                    .displayItems((parameters, output) -> {
                        output.accept(Moditems.Iron_Sword);
                        output.accept(Moditems.Dagger);
                        output.accept(Moditems.Boxing_Gloves);
                        output.accept(Moditems.Vampiric_Scythe);
                        output.accept(Moditems.Resilient_Agate);
                        output.accept(Moditems.Plume_Of_Enchantment);
                        output.accept(Moditems.Flowborn_Crystal);
                        output.accept(Moditems.Spell_Tome);
                        output.accept(Moditems.Sapphire);
                        output.accept(Moditems.Mystic_Page);
                        output.accept(Moditems.Cloth_Jerkin);
                        output.accept(Moditems.Anti_Magic_Cloak);
                        output.accept(Moditems.Lightfoot_Shoes);
                        output.accept(Moditems.Hunting_Knife);
                        output.accept(Moditems.Knowledge_Gem);
                        output.accept(Moditems.Thunderclap_Brand);
                        output.accept(Moditems.Swiftstrike_Lance);
                        output.accept(Moditems.Storm_Sword);
                        output.accept(Moditems.Corona);
                        output.accept(Moditems.Berserker_Fury);
                        output.accept(Moditems.Meteor);
                        output.accept(Moditems.Swiftstrike_Spear);
                        output.accept(Moditems.Forged_Steel_Blade);
                        output.accept(Moditems.Bloodsoul);
                        output.accept(Moditems.Cloud_Piercer);
                        output.accept(Moditems.Sage_Codex);
                        output.accept(Moditems.Grand_Staff);
                        output.accept(Moditems.Blood_Clan_Grimoire);
                        output.accept(Moditems.Stone_Of_Sorcery);
                        output.accept(Moditems.Cloudspirit_Wood);
                        output.accept(Moditems.Swift_Armor);
                        output.accept(Moditems.Belt_Of_Strength);
                        output.accept(Moditems.Clandestine_Cape);
                        output.accept(Moditems.Frosthold_Targe);
                        output.accept(Moditems.Guardian_Armor);
                        output.accept(Moditems.Agate_Heart_Mirror);
                        output.accept(Moditems.Nettle_Gauntlet);
                        output.accept(Moditems.Heaven_And_Earth_Stone);
                        output.accept(Moditems.Boots_Of_Fortitude);
                        output.accept(Moditems.Boots_Of_Resistance);
                        output.accept(Moditems.Boots_Of_Tranquility);
                        output.accept(Moditems.Boots_Of_The_Arcane);
                        output.accept(Moditems.Rapid_Boots);
                        output.accept(Moditems.Boots_Of_Deftness);
                        output.accept(Moditems.Guerrilla_Machete);
                        output.accept(Moditems.Chasing_Blade);
                        output.accept(Moditems.Patrol_Axe);
                        output.accept(Moditems.Honor_Guard);
                        output.accept(Moditems.Extreme_Shadow);
                        output.accept(Moditems.Famous_Blade_Siming);
                        output.accept(Moditems.Starbreaker);
                        output.accept(Moditems.Demonsbane);
                        output.accept(Moditems.Deepfrost_Siege);
                        output.accept(Moditems.Mortal_Reminder);
                        output.accept(Moditems.Pure_Sky);
                        output.accept(Moditems.Doomsday);
                        output.accept(Moditems.Bloodweeper);
                        output.accept(Moditems.Eternity_Blade);
                        output.accept(Moditems.Master_Sword);
                        output.accept(Moditems.Sparkforged_Dagger);
                        output.accept(Moditems.Shadow_Blade);
                        output.accept(Moditems.Axe_Of_Torment);
                        output.accept(Moditems.Fell_The_Mighty);
                        output.accept(Moditems.Sunchaser);
                        output.accept(Moditems.Daybreaker_Of_Virtue);
                        output.accept(Moditems.Windchaser);
                        output.accept(Moditems.Shadow_Sleeve_Arrow);
                        output.accept(Moditems.Splendor);
                        output.accept(Moditems.Blazing_Dominator);
                        output.accept(Moditems.Twilight_Stream);
                        output.accept(Moditems.Golden_Blade);
                        output.accept(Moditems.Nightmares_Fang);
                        output.accept(Moditems.Holy_Grail);
                        output.accept(Moditems.Void_Staff);
                        output.accept(Moditems.Savants_Wrath);
                        output.accept(Moditems.Scepter_Of_Reverberation);
                        output.accept(Moditems.Mask_Of_Agony);
                        output.accept(Moditems.Stave_Of_Sorcery);
                        output.accept(Moditems.Prophecy_Of_Time);
                        output.accept(Moditems.Breakthrough_Robe);
                        output.accept(Moditems.Tome_Of_Wisdom);
                        output.accept(Moditems.Insatiable_Tome);
                        output.accept(Moditems.Frost_Staff);
                        output.accept(Moditems.Spikemail);
                        output.accept(Moditems.Blood_Rage);
                        output.accept(Moditems.Frost_Impact);
                        output.accept(Moditems.Dragons_Rage);
                        output.accept(Moditems.Red_Lotus_Cape);
                        output.accept(Moditems.Overlords_Platemail);
                        output.accept(Moditems.Dawnlight);
                        output.accept(Moditems.Ominous_Premonition);
                        output.accept(Moditems.Eye_Of_The_Phoenix);
                        output.accept(Moditems.Sirens_Cloak);
                        output.accept(Moditems.Glacial_Buckler);
                        output.accept(Moditems.Sages_Sanctuary);
                        output.accept(Moditems.Cuirass_Of_Savagery);
                        output.accept(Moditems.Longnight_Guardian);
                        output.accept(Moditems.Ice_Mark_Grip);
                        output.accept(Moditems.Rune_Sword);
                        output.accept(Moditems.Greeds_Bite);
                        output.accept(Moditems.Giants_Grip);
                        output.accept(Moditems.Guardian_Redemption);
                        output.accept(Moditems.Guardian_Wolfsprint);
                        output.accept(Moditems.Guardian_Radiance);
                        output.accept(Moditems.Crimson_Shadow_Redemption);
                        output.accept(Moditems.Crimson_Shadow_Wolfsprint);
                        output.accept(Moditems.Crimson_Shadow_Radiance);
                        output.accept(Moditems.Warmogs_Armor);
                        output.accept(Moditems.Spear_Of_Shojin);
                        output.accept(Moditems.Giant_Slayer);
                        output.accept(Moditems.Steraks_Gage);
                        output.accept(Moditems.Steadfast_Heart);
                        output.accept(Moditems.Krakens_Wrath);
                        output.accept(Moditems.Hand_Of_Justice);
                        output.accept(Moditems.Dragons_Claw);
                        output.accept(Moditems.Bloodthirster);
                        output.accept(Moditems.Protectors_Vow);
                        output.accept(Moditems.Titans_Resolve);
                        output.accept(Moditems.Crownguard);
                        output.accept(Moditems.Radiant_Warmogs_Armor);
                        output.accept(Moditems.Radiant_Spear_Of_Shojin);
                        output.accept(Moditems.Radiant_Giant_Slayer);
                        output.accept(Moditems.Radiant_Steraks_Gage);
                        output.accept(Moditems.Radiant_Steadfast_Heart);
                        output.accept(Moditems.Radiant_Krakens_Wrath);
                        output.accept(Moditems.Radiant_Hand_Of_Justice);
                        output.accept(Moditems.Radiant_Dragons_Claw);
                        output.accept(Moditems.Radiant_Bloodthirster);
                        output.accept(Moditems.Radiant_Protectors_Vow);
                        output.accept(Moditems.Radiant_Titans_Resolve);
                        output.accept(Moditems.Victory_Rush);
                        output.accept(Moditems.Time_Distortion);
                        output.accept(Moditems.Gentle_But_Cruel);
                        output.accept(Moditems.Awaiting_System_Response);
                        output.accept(Moditems.Leading_The_Way);
                        output.accept(Moditems.Resurgence);
                        output.accept(Moditems.Unyielding_Will);
                        output.accept(Moditems.Because_Were_Family);
                        output.accept(Moditems.Trotter_Market);
                        output.accept(Moditems.Cycle_Of_Life);
                        output.accept(Moditems.Prana_Extirpated);
                        output.accept(Moditems.Shuhus_Gift);
                        output.accept(Moditems.Bleak_Breeds_Bliss);
                        output.accept(Moditems.One_With_The_Sword);
                        output.accept(Moditems.Gourdful_Of_Elixir);
                        output.accept(Moditems.Crescent_Transmigration);
                        output.accept(Moditems.Righteous_Heart);
                        output.accept(Moditems.Possession);
                        output.accept(Moditems.Quartet_Finesse);
                        output.accept(Moditems.Thunderhunt);
                        output.accept(Moditems.Flashforge);
                        output.accept(Moditems.Mistdance_Manifest);
                        output.accept(Moditems.Sublime_Object);
                        output.accept(Moditems.Somatotypical_Helix);
                        output.accept(Moditems.Shot_Loaded_Right);
                        output.accept(Moditems.Cogito_Ergo_Sum);
                        output.accept(Moditems.Red_Herring);
                        output.accept(Moditems.Loom_Of_Fates_Caprice);
                        output.accept(Moditems.Atop_Rainleaf_Hangs_Oneness);
                        output.accept(Moditems.Tonal_Resonance);
                        output.accept(Moditems.Chrysalid_Pyronexus);
                        output.accept(Moditems.Fang_Of_Flare_Flaying);
                        output.accept(Moditems.Five_Peas_In_A_Pod);
                        output.accept(Moditems.Ninja_Tech_Endurance_Gauge);
                        output.accept(Moditems.Fortune_Follows_Where_Virtue_Spreads);
                        output.accept(Moditems.The_Sorrowing_Body);
                        output.accept(Moditems.Hand_Them_Over);
                        output.accept(Moditems.Sword_Dance_Of_The_Golden_Rose);
                        output.accept(Moditems.Busy_As_Tribbie);
                        output.accept(Moditems.Blood_For_Blood);
                        output.accept(Moditems.Tetrad_Wisdom_Reigns_Thrice);
                        output.accept(Moditems.The_Hospitable_Dolosian);
                        output.accept(Moditems.Desolation_Across_Palms);
                        output.accept(Moditems.First_Light_Heals_The_World);
                        output.accept(Moditems.The_Sirens_Sing);
                        output.accept(Moditems.Ave_Imperator);
                        output.accept(Moditems.With_Me_This_Night);
                        output.accept(Moditems.Of_Virtue_Forms_Unfold);
                        output.accept(Moditems.Pyric_Corpus);
                        output.accept(Moditems.Almighty_Companion);
                        output.accept(Moditems.Hearts_Gather_As_One);
                        output.accept(Moditems.Dragon_Reactor_Core);
                        output.accept(Moditems.Minds_Eye_True);
                        output.accept(Moditems.Gem_Magecraft);
                        output.accept(Moditems.Amuse_Me_To_The_Fullest);
                        output.accept(Moditems.Who_Is_Afraid_Of_Constance);
                        output.accept(Moditems.Sleight_Of_Sparx_Hand);
                        output.accept(Moditems.Behold_Wherever_Light_Unfolds);
                        output.accept(Moditems.Rancor_Enmity_Reprisal);
                        output.accept(Moditems.Youth_Halcyon_Evermore);
                        output.accept(Moditems.Carry_Win);
                        output.accept(Moditems.Karma_Due);
                        output.accept(Moditems.Of_Fire_And_Far_Faring);
                        output.accept(Moditems.Wings_Heed_No_Borders);
                        output.accept(Moditems.Ante_Up_The_Abyss);
                        output.accept(Moditems.Grow_Grace_From_Grit);
                        output.accept(Moditems.Wonders_Them);
                    }).build());

    // === 合成材料专用标签页 ===
    public static final Supplier<CreativeModeTab> CHIMERA_MATERIALS_TAB =
            CREATIVE_MODE_TABS.register("chimera_materials_tab", () -> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(Moditems.Talent_Core.get()))
                    .title(Component.translatable("itemGroup.chimera_materials_tab"))
                    .displayItems((parameters, output) -> {
                        output.accept(Moditems.Talent_Core);
                    }).build());

    /** 缝合怪物品 */
    public static final Supplier<CreativeModeTab> CHIMERA_ITEM_TAB =
            CREATIVE_MODE_TABS.register("chimera_item_tab", () -> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(Moditems.Iron_Armor_Repair_Kit.get()))
                    .title(Component.translatable("itemGroup.chimera_item_tab"))
                    .displayItems((parameters, output) -> {
                        output.accept(Moditems.Iron_Armor_Repair_Kit);
                        output.accept(Moditems.Golden_Armor_Repair_Kit);
                        output.accept(Moditems.Diamond_Armor_Repair_Kit);
                        output.accept(Moditems.Netherite_Armor_Repair_Kit);
                    }).build());

    public static void register(IEventBus eventBus){
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
