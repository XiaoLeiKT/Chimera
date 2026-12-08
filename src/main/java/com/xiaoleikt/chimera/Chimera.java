package com.xiaoleikt.chimera;

import com.xiaoleikt.chimera.item.ModCreativeModeTabs;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import com.xiaoleikt.chimera.item.Moditems;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.network.protocol.game.ClientboundEntityEventPacket;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import top.theillusivec4.curios.api.CuriosApi;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.core.particles.DustParticleOptions;
import org.joml.Vector3f;
import com.xiaoleikt.chimera.ModEffects;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.effect.MobEffect;


// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(Chimera.MOD_ID)
public class Chimera {
    // Define mod id in a common place for everything to reference
    public static final String MOD_ID = "chimera";
    // Directly reference a slf4j logger
    public static final Logger LOGGER = LogUtils.getLogger();

    // The constructor for the mod class is the first code that is run when your mod is loaded.
    // FML will recognize some parameter types like IEventBus or ModContainer and pass them in automatically.
    public Chimera(IEventBus modEventBus, ModContainer modContainer) {
        ModGameRules.bootstrap();
        // Register the commonSetup method for modloading
        modEventBus.addListener(this::commonSetup);

        Moditems.register(modEventBus);
        ModEffects.register(modEventBus);
        ModDataComponents.register(modEventBus);
        ModAttachments.register(modEventBus);
        ModCreativeModeTabs.register(modEventBus);
        // Register ourselves for server and other game events we are interested in.
        // Note that this is necessary if and only if we want *this* class (Chimera) to respond directly to events.
        // Do not add this line if there are no @SubscribeEvent-annotated functions in this class, like onServerStarting() below.
        NeoForge.EVENT_BUS.register(this);
        NeoForge.EVENT_BUS.addListener(this::onCriticalHit);
        NeoForge.EVENT_BUS.addListener(this::onLivingDamagePost);
        NeoForge.EVENT_BUS.addListener(this::onCurioEquip);
        NeoForge.EVENT_BUS.addListener(this::onLivingDamage);
        NeoForge.EVENT_BUS.addListener(this::onHuntingHit);
        NeoForge.EVENT_BUS.addListener(this::onExperienceDrop);
        NeoForge.EVENT_BUS.addListener(this::onHuntedAttack);
        NeoForge.EVENT_BUS.addListener(this::onKnowledgeGemTick);
        NeoForge.EVENT_BUS.addListener(this::onPlayerRespawn);
        NeoForge.EVENT_BUS.addListener(this::onPlayerTickRespawnHeal);
        NeoForge.EVENT_BUS.addListener(this::onPlayerLogout);
        NeoForge.EVENT_BUS.addListener(this::onPlayerLogin);
        NeoForge.EVENT_BUS.addListener(this::onPlayerTickLoginHeal);
        NeoForge.EVENT_BUS.addListener(this::onBootsDamageReduction);
        NeoForge.EVENT_BUS.addListener(this::onBootsOfResistanceTick);
        NeoForge.EVENT_BUS.addListener(this::onBootsOfTheArcaneTick);
        NeoForge.EVENT_BUS.addListener(this::onRapidBootsAttack);
        NeoForge.EVENT_BUS.addListener(this::onBootsOfDeftnessTick);
        NeoForge.EVENT_BUS.addListener(this::onGuerrillaMacheteHit);
        NeoForge.EVENT_BUS.addListener(this::onGuerrillaMacheteKill);
        NeoForge.EVENT_BUS.addListener(this::onChasingBladeHit);
        NeoForge.EVENT_BUS.addListener(this::onHonorGuardTick);
        NeoForge.EVENT_BUS.addListener(this::onExtremeShadowTick);
        NeoForge.EVENT_BUS.addListener(this::onCrimsonShadowTick);
        NeoForge.EVENT_BUS.addListener(this::onArmorPenetrationHit);
        NeoForge.EVENT_BUS.addListener(this::onDemonsbaneTick);
        NeoForge.EVENT_BUS.addListener(this::onDeepfrostSiegeHit);
        NeoForge.EVENT_BUS.addListener(this::onLivingHeal);
        NeoForge.EVENT_BUS.addListener(this::onMortalReminderTick);
        NeoForge.EVENT_BUS.addListener(this::onMortalReminderHit);
        NeoForge.EVENT_BUS.addListener(this::onPureSkyHit);
        NeoForge.EVENT_BUS.addListener(this::onMalfunctionAttack);
        NeoForge.EVENT_BUS.addListener(this::onDoomsdayHit);
        NeoForge.EVENT_BUS.addListener(this::onBloodweeperTick);
        NeoForge.EVENT_BUS.addListener(this::onMasterSwordHit);
        NeoForge.EVENT_BUS.addListener(this::onSparkforgedDaggerHit);
        NeoForge.EVENT_BUS.addListener(this::onShadowBladeHit);
        NeoForge.EVENT_BUS.addListener(this::onShadowBladeTick);
        NeoForge.EVENT_BUS.addListener(this::onAxeOfTormentHit);
        NeoForge.EVENT_BUS.addListener(this::onFellTheMightyHit);
        NeoForge.EVENT_BUS.addListener(this::onSunchaserTick);
        NeoForge.EVENT_BUS.addListener(this::onWindchaserHit);
        NeoForge.EVENT_BUS.addListener(this::onWindchaserTick);
        NeoForge.EVENT_BUS.addListener(this::onWindchaserDamage);
        NeoForge.EVENT_BUS.addListener(this::onShadowSleeveArrowTick);
        NeoForge.EVENT_BUS.addListener(this::onSplendorTick);
        NeoForge.EVENT_BUS.addListener(this::onSplendorAttack);
        NeoForge.EVENT_BUS.addListener(this::onSplendorEffect);
        NeoForge.EVENT_BUS.addListener(this::onBlazingDominatorTick);
        NeoForge.EVENT_BUS.addListener(this::onBlazingDominatorClearEffect);
        NeoForge.EVENT_BUS.addListener(this::onTwilightStreamHit);
        NeoForge.EVENT_BUS.addListener(this::onGoldenBladeHit);
        NeoForge.EVENT_BUS.addListener(this::onGoldenBladeTick);
        NeoForge.EVENT_BUS.addListener(this::onNightmaresFangHit);
        NeoForge.EVENT_BUS.addListener(this::onHolyGrailTick);
        NeoForge.EVENT_BUS.addListener(this::onScepterOfReverberationHit);
        NeoForge.EVENT_BUS.addListener(this::onMaskOfAgonyHit);
        NeoForge.EVENT_BUS.addListener(this::onStaveOfSorceryHit);
        NeoForge.EVENT_BUS.addListener(this::onProphecyOfTimeTick);
        NeoForge.EVENT_BUS.addListener(this::onBreakthroughRobeTick);
        NeoForge.EVENT_BUS.addListener(this::onTomeOfWisdomDealtDamage);
        NeoForge.EVENT_BUS.addListener(this::onTomeOfWisdomTakeDamage);
        NeoForge.EVENT_BUS.addListener(this::onFrostStaffHit);
        NeoForge.EVENT_BUS.addListener(this::onSpikemailReflect);
        NeoForge.EVENT_BUS.addListener(this::onBloodRageHit);
        NeoForge.EVENT_BUS.addListener(this::onFrostImpactDebuff);
        NeoForge.EVENT_BUS.addListener(this::onDragonsRageHit);
        NeoForge.EVENT_BUS.addListener(this::onRedLotusCapeTick);
        NeoForge.EVENT_BUS.addListener(this::onOverlordsPlatemailTick);
        NeoForge.EVENT_BUS.addListener(this::onOverlordsPlatemailHurt);
        NeoForge.EVENT_BUS.addListener(this::onDawnlightHit);
        NeoForge.EVENT_BUS.addListener(this::onOminousPremonitionHit);
        NeoForge.EVENT_BUS.addListener(this::onOminousPremonitionTick);
        NeoForge.EVENT_BUS.addListener(this::onSirensCloakTick);
        NeoForge.EVENT_BUS.addListener(this::onGlacialBucklerHurt);
        NeoForge.EVENT_BUS.addListener(this::onGlacialBucklerTick);
        NeoForge.EVENT_BUS.addListener(this::onSageSanctuaryRevive);
        NeoForge.EVENT_BUS.addListener(this::onSageSanctuaryTick);
        NeoForge.EVENT_BUS.addListener(this::onSageSanctuaryAttack);
        NeoForge.EVENT_BUS.addListener(this::onCuirassOfSavageryHurt);
        NeoForge.EVENT_BUS.addListener(this::onCuirassOfSavageryTick);
        NeoForge.EVENT_BUS.addListener(this::onCuirassOfSavageryDamage);
        NeoForge.EVENT_BUS.addListener(this::onLongnightGuardianHurt);
        NeoForge.EVENT_BUS.addListener(this::onLongnightGuardianSlowResist);
        NeoForge.EVENT_BUS.addListener(this::onIceMarkGripHit);
        NeoForge.EVENT_BUS.addListener(this::onGuardianRedemptionTick);
        NeoForge.EVENT_BUS.addListener(this::onGuardianWolfsprintTick);
        NeoForge.EVENT_BUS.addListener(this::onGuardianRadianceTick);
        NeoForge.EVENT_BUS.addListener(this::onCrimsonShadowRedemptionTick);
        NeoForge.EVENT_BUS.addListener(this::onCrimsonShadowWolfsprintTick);
        NeoForge.EVENT_BUS.addListener(this::onSpearOfShojinHit);
        NeoForge.EVENT_BUS.addListener(this::onGiantSlayerHit);
        NeoForge.EVENT_BUS.addListener(this::onSteraksGageTick);
        NeoForge.EVENT_BUS.addListener(this::onSteadfastHeartTick);
        NeoForge.EVENT_BUS.addListener(this::onKrakensWrathHit);
        NeoForge.EVENT_BUS.addListener(this::onKrakensWrathTick);
        NeoForge.EVENT_BUS.addListener(this::onHandOfJusticeTick);
        NeoForge.EVENT_BUS.addListener(this::onDragonsClawTick);
        NeoForge.EVENT_BUS.addListener(this::onBloodthirsterTick);
        NeoForge.EVENT_BUS.addListener(this::onCrownguardDamage);
        NeoForge.EVENT_BUS.addListener(this::onCrownguardTick);
        NeoForge.EVENT_BUS.addListener(this::onProtectorsVowTick);
        NeoForge.EVENT_BUS.addListener(this::onTitansResolveDamage);
        NeoForge.EVENT_BUS.addListener(this::onTitansResolveTick);
        NeoForge.EVENT_BUS.addListener(this::onTitansResolveImmune);
        NeoForge.EVENT_BUS.addListener(this::onRadiantSpearOfShojinHit);
        NeoForge.EVENT_BUS.addListener(this::onRadiantGiantSlayerHit);
        NeoForge.EVENT_BUS.addListener(this::onRadiantSteraksGageTick);
        NeoForge.EVENT_BUS.addListener(this::onRadiantSteadfastHeartTick);
        NeoForge.EVENT_BUS.addListener(this::onRadiantKrakensWrathHit);
        NeoForge.EVENT_BUS.addListener(this::onRadiantKrakensWrathTick);
        NeoForge.EVENT_BUS.addListener(this::onRadiantHandOfJusticeTick);
        NeoForge.EVENT_BUS.addListener(this::onRadiantDragonsClawTick);
        NeoForge.EVENT_BUS.addListener(this::onRadiantBloodthirsterTick);
        NeoForge.EVENT_BUS.addListener(this::onRadiantProtectorsVowTick);
        NeoForge.EVENT_BUS.addListener(this::onRadiantTitansResolveDamage);
        NeoForge.EVENT_BUS.addListener(this::onRadiantTitansResolveTick);
        NeoForge.EVENT_BUS.addListener(this::onRadiantTitansResolveImmune);
        NeoForge.EVENT_BUS.addListener(this::onVictoryRushHit);
        NeoForge.EVENT_BUS.addListener(this::onTimeDistortionHit);
        NeoForge.EVENT_BUS.addListener(this::onGentleButCruelHit);
        NeoForge.EVENT_BUS.addListener(this::onAwaitingSystemResponseHit);
        NeoForge.EVENT_BUS.addListener(this::onLeadingTheWayHit);
        NeoForge.EVENT_BUS.addListener(this::onLeadingTheWayTick);
        NeoForge.EVENT_BUS.addListener(this::onResurgenceKill);
        NeoForge.EVENT_BUS.addListener(this::onUnyieldingWillRevive);
        NeoForge.EVENT_BUS.addListener(this::onBecauseWereFamilyReduceDamage);
        NeoForge.EVENT_BUS.addListener(this::onBecauseWereFamilyCounter);
        NeoForge.EVENT_BUS.addListener(this::onTrotterMarketHit);
        NeoForge.EVENT_BUS.addListener(this::onTrotterMarketTick);
        NeoForge.EVENT_BUS.addListener(this::onTrotterMarketRightClick);
        NeoForge.EVENT_BUS.addListener(this::onCycleOfLifeHit);
        NeoForge.EVENT_BUS.addListener(this::onPranaExtirpatedHit);
        NeoForge.EVENT_BUS.addListener(this::onPranaExtirpatedExpired);
        NeoForge.EVENT_BUS.addListener(this::onShuhusGiftHurt);
        NeoForge.EVENT_BUS.addListener(this::onMisfortuneAvoidanceHurt);
        NeoForge.EVENT_BUS.addListener(this::onBleakBreedsBlissTick);
        NeoForge.EVENT_BUS.addListener(this::onOneWithTheSwordHit);
        NeoForge.EVENT_BUS.addListener(this::onInvigorationHurt);
        NeoForge.EVENT_BUS.addListener(this::onGourdfulOfElixirTick);
        NeoForge.EVENT_BUS.addListener(this::onGourdfulOfElixirProtect);
        NeoForge.EVENT_BUS.addListener(this::onCrescentTransmigrationAttack);
        NeoForge.EVENT_BUS.addListener(this::onCrescentMoonlightGain);
        NeoForge.EVENT_BUS.addListener(this::onRighteousHeartDamage);
        NeoForge.EVENT_BUS.addListener(this::onRighteousHeartHit);
        NeoForge.EVENT_BUS.addListener(this::onDivineProvisionHeal);
        NeoForge.EVENT_BUS.addListener(this::onPossessionHit);
        NeoForge.EVENT_BUS.addListener(this::onAshenRoastHurt);
        NeoForge.EVENT_BUS.addListener(this::onQuartetFinesseHit);
        NeoForge.EVENT_BUS.addListener(this::onQuartetFinesseTick);
        NeoForge.EVENT_BUS.addListener(this::onThunderhuntDamage);
        NeoForge.EVENT_BUS.addListener(this::onThunderhuntOwnerHit);
        NeoForge.EVENT_BUS.addListener(this::onThunderhuntAllyHit);
        NeoForge.EVENT_BUS.addListener(this::onFlashforgeHurt);
        NeoForge.EVENT_BUS.addListener(this::onMistdanceHit);
        NeoForge.EVENT_BUS.addListener(this::onMistdanceKill);
        NeoForge.EVENT_BUS.addListener(this::onSublimeObjectHit);
        NeoForge.EVENT_BUS.addListener(this::onSomatotypicalTick);
        NeoForge.EVENT_BUS.addListener(this::onSomatotypicalCleanup);
        NeoForge.EVENT_BUS.addListener(this::onSomatotypicalHit);
        NeoForge.EVENT_BUS.addListener(this::onShotLoadedAura);
        NeoForge.EVENT_BUS.addListener(this::onShotLoadedDebuffImmune);
        NeoForge.EVENT_BUS.addListener(this::onShotLoadedHurt);
        NeoForge.EVENT_BUS.addListener(this::onShotLoadedAttack);
        NeoForge.EVENT_BUS.addListener(this::onCogitoHit);
        NeoForge.EVENT_BUS.addListener(this::onFigmentHurt);
        NeoForge.EVENT_BUS.addListener(this::onRedHerringHungerWatch);
        NeoForge.EVENT_BUS.addListener(this::onSourcedEffectAdded);
        NeoForge.EVENT_BUS.addListener(this::onLoomOfFatesHit);
        NeoForge.EVENT_BUS.addListener(this::onCrimsonKnotDamage);
        NeoForge.EVENT_BUS.addListener(this::onAtopRainleafHit);
        NeoForge.EVENT_BUS.addListener(this::onAtopRainleafTick);
        NeoForge.EVENT_BUS.addListener(this::onTonalResonanceAllyHit);
        NeoForge.EVENT_BUS.addListener(this::onCompleteCombustionArmorPen);
        NeoForge.EVENT_BUS.addListener(this::onCompleteCombustionAttack);
        NeoForge.EVENT_BUS.addListener(this::onChrysalidTick);
        NeoForge.EVENT_BUS.addListener(this::onChrysalidHurt);
        NeoForge.EVENT_BUS.addListener(this::onFangTick);
        NeoForge.EVENT_BUS.addListener(this::onFangAttack);
        NeoForge.EVENT_BUS.addListener(this::onFivePeasHit);
        NeoForge.EVENT_BUS.addListener(this::onFivePeasTick);
        NeoForge.EVENT_BUS.addListener(this::onStandoffHurtWearer);
        NeoForge.EVENT_BUS.addListener(this::onNinjaGaugeHit);
        NeoForge.EVENT_BUS.addListener(this::onCloudflameIgnoredHit);
        NeoForge.EVENT_BUS.addListener(this::onFortuneFollowsTick);
        NeoForge.EVENT_BUS.addListener(this::onSorrowingBodyTick);
        NeoForge.EVENT_BUS.addListener(this::onHandThemOverHit);
        NeoForge.EVENT_BUS.addListener(this::onInterpretationDamage);
        NeoForge.EVENT_BUS.addListener(this::onGoldenRoseHit);
        NeoForge.EVENT_BUS.addListener(this::onGoldenRoseHurt);
        NeoForge.EVENT_BUS.addListener(this::onGoldenRoseTick);
        NeoForge.EVENT_BUS.addListener(this::onGoldenRoseOwnerDeath);
        NeoForge.EVENT_BUS.addListener(this::onBusyAsTribbieHit);
        NeoForge.EVENT_BUS.addListener(this::onVendettaExpired);
        NeoForge.EVENT_BUS.addListener(this::onVendettaRemoved);
        NeoForge.EVENT_BUS.addListener(this::onBloodForBloodTick);
        NeoForge.EVENT_BUS.addListener(this::onBloodForBloodAttack);
        NeoForge.EVENT_BUS.addListener(this::onBloodForBloodLethal);
        NeoForge.EVENT_BUS.addListener(this::onGodslayerTick);
        NeoForge.EVENT_BUS.addListener(this::onTetradWisdomHit);
        NeoForge.EVENT_BUS.addListener(this::onTetradWisdomDamage);
        NeoForge.EVENT_BUS.addListener(this::onBaredQualityHit);
        NeoForge.EVENT_BUS.addListener(this::onHospitableHit);
        NeoForge.EVENT_BUS.addListener(this::onHospitableAllyHit);
        NeoForge.EVENT_BUS.addListener(this::onCastoriceDamageBoost);
        NeoForge.EVENT_BUS.addListener(this::onRoarRumblesDamage);
        NeoForge.EVENT_BUS.addListener(this::onDesolationHurt);
        NeoForge.EVENT_BUS.addListener(this::onDragonGuard);
        NeoForge.EVENT_BUS.addListener(this::onDesolationTick);
        NeoForge.EVENT_BUS.addListener(this::onFirstLightAttack);
        NeoForge.EVENT_BUS.addListener(this::onIcaGuard);
        NeoForge.EVENT_BUS.addListener(this::onIcaHealOnLoss);
        NeoForge.EVENT_BUS.addListener(this::onSirenSongHit);
        NeoForge.EVENT_BUS.addListener(this::onSirenAttackApply);
        NeoForge.EVENT_BUS.addListener(this::onAttackClearIframes);
        NeoForge.EVENT_BUS.addListener(this::onImperatorTick);
        NeoForge.EVENT_BUS.addListener(this::onImperatorAllyHit);
        NeoForge.EVENT_BUS.addListener(this::onImperatorArmorPen);
        NeoForge.EVENT_BUS.addListener(this::onImperatorEffectRemoved);
        NeoForge.EVENT_BUS.addListener(this::onImperatorEffectExpired);
        NeoForge.EVENT_BUS.addListener(this::onEveyAttack);
        NeoForge.EVENT_BUS.addListener(this::onEveyGuard);
        NeoForge.EVENT_BUS.addListener(this::onEveyHurt);
        NeoForge.EVENT_BUS.addListener(this::onEveyTick);
        NeoForge.EVENT_BUS.addListener(this::onEveyDebuffImmune);
        NeoForge.EVENT_BUS.addListener(this::onEveyDamageBonus);
        NeoForge.EVENT_BUS.addListener(this::onComradeDebuff);
        NeoForge.EVENT_BUS.addListener(this::onPyricAttack);
        NeoForge.EVENT_BUS.addListener(this::onPyricHurt);
        NeoForge.EVENT_BUS.addListener(this::onKhaslanaGuard);
        NeoForge.EVENT_BUS.addListener(this::onKhaslanaLethal);
        NeoForge.EVENT_BUS.addListener(this::onPyricDebuffImmune);
        NeoForge.EVENT_BUS.addListener(this::onPyricEffectReceived);
        NeoForge.EVENT_BUS.addListener(this::onPyricTick);
        NeoForge.EVENT_BUS.addListener(this::onTonalResonanceTick);
        NeoForge.EVENT_BUS.addListener(this::onMemAttack);
        NeoForge.EVENT_BUS.addListener(this::onMemTick);
        NeoForge.EVENT_BUS.addListener(this::onMemSupportDamage);
        NeoForge.EVENT_BUS.addListener(this::onFoodEaten);
        NeoForge.EVENT_BUS.addListener(this::onHeartsAttack);
        NeoForge.EVENT_BUS.addListener(this::onHeartsTick);
        NeoForge.EVENT_BUS.addListener(this::onHeartsDamageBoost);
        NeoForge.EVENT_BUS.addListener(this::onCyreneDomainDamage);
        NeoForge.EVENT_BUS.addListener(this::onCyreneBuffDamage);
        NeoForge.EVENT_BUS.addListener(this::onHeartsLinkageSupport);
        NeoForge.EVENT_BUS.addListener(this::onHeartsLinkageFood);
        NeoForge.EVENT_BUS.addListener(this::onHeartsLinkagePost);
        NeoForge.EVENT_BUS.addListener(this::onHeartsStrifeImmune);
        NeoForge.EVENT_BUS.addListener(this::onHeartsTrickeryArmor);
        NeoForge.EVENT_BUS.addListener(this::onTrickeryArmorTick);
        NeoForge.EVENT_BUS.addListener(this::onCurioRemovalCleanup);
        NeoForge.EVENT_BUS.addListener(this::onDragonCoreAttack);
        NeoForge.EVENT_BUS.addListener(this::onDragonCoreAllyHit);
        NeoForge.EVENT_BUS.addListener(this::onMindsEyeAllyHit);
        NeoForge.EVENT_BUS.addListener(this::onGemAttack);
        NeoForge.EVENT_BUS.addListener(this::onGemTick);
        NeoForge.EVENT_BUS.addListener(this::onGemLinkageAttack);
        NeoForge.EVENT_BUS.addListener(this::onKingAllyHit);
        NeoForge.EVENT_BUS.addListener(this::onKingTick);
        NeoForge.EVENT_BUS.addListener(this::onKingArmorPen);
        NeoForge.EVENT_BUS.addListener(this::onKingLinkageAttack);
        NeoForge.EVENT_BUS.addListener(this::onConstanceAttack);
        NeoForge.EVENT_BUS.addListener(this::onConstanceArmorPen);
        NeoForge.EVENT_BUS.addListener(this::onSparxTick);
        NeoForge.EVENT_BUS.addListener(this::onSparxAttack);
        NeoForge.EVENT_BUS.addListener(this::onSparxBangerExpired);
        NeoForge.EVENT_BUS.addListener(this::onBeholdTick);
        NeoForge.EVENT_BUS.addListener(this::onBeholdArmorPen);
        NeoForge.EVENT_BUS.addListener(this::onSinisterWhisperHurt);
        NeoForge.EVENT_BUS.addListener(this::onBeholdBonusHit);
        NeoForge.EVENT_BUS.addListener(this::onBeholdBangerExpired);
        NeoForge.EVENT_BUS.addListener(this::onRancorAttack);
        NeoForge.EVENT_BUS.addListener(this::onRancorAllyBaitHit);
        NeoForge.EVENT_BUS.addListener(this::onRancorTick);
        NeoForge.EVENT_BUS.addListener(this::onYouthTick);
        NeoForge.EVENT_BUS.addListener(this::onYouthAttack);
        NeoForge.EVENT_BUS.addListener(this::onYouthBangerExpired);
        NeoForge.EVENT_BUS.addListener(this::onCarryTick);
        NeoForge.EVENT_BUS.addListener(this::onCarryUseItem);
        NeoForge.EVENT_BUS.addListener(this::onCarryHurt);
        NeoForge.EVENT_BUS.addListener(this::onCarryAttackPre);
        NeoForge.EVENT_BUS.addListener(this::onCarryDebuffImmune);
        NeoForge.EVENT_BUS.addListener(this::onKarmaTick);
        NeoForge.EVENT_BUS.addListener(this::onBalefireDamageTaken);
        NeoForge.EVENT_BUS.addListener(this::onKarmaAttack);
        NeoForge.EVENT_BUS.addListener(this::onKarmaFatal);
        NeoForge.EVENT_BUS.addListener(this::onTauntTick);
        NeoForge.EVENT_BUS.addListener(this::onFaringTick);
        NeoForge.EVENT_BUS.addListener(this::onStarblazerArmorPen);
        NeoForge.EVENT_BUS.addListener(this::onFaringAttack);
        NeoForge.EVENT_BUS.addListener(this::onFaringProtocol);
        NeoForge.EVENT_BUS.addListener(this::onWingsTick);
        NeoForge.EVENT_BUS.addListener(this::onWingsAtmosphereGain);
        NeoForge.EVENT_BUS.addListener(this::onWingsAttack);
        NeoForge.EVENT_BUS.addListener(this::onWingsTransferDamage);
        NeoForge.EVENT_BUS.addListener(this::onGuestAttack);
        NeoForge.EVENT_BUS.addListener(this::onWingsUseItem);
        NeoForge.EVENT_BUS.addListener(this::onAnteTick);
        NeoForge.EVENT_BUS.addListener(this::onAnteAttack);
        NeoForge.EVENT_BUS.addListener(this::onAnteBangerExpired);
        NeoForge.EVENT_BUS.addListener(this::onGritAttack);
        NeoForge.EVENT_BUS.addListener(this::onGritDamageTransfer);
        NeoForge.EVENT_BUS.addListener(this::onGritTick);
        NeoForge.EVENT_BUS.addListener(this::onGritBangerExtra);
        NeoForge.EVENT_BUS.addListener(this::onWondersTick);
        NeoForge.EVENT_BUS.addListener(this::onWondersAttack);
        NeoForge.EVENT_BUS.addListener(this::onEmanatorAttack);
        NeoForge.EVENT_BUS.addListener(this::onWondersRecordDamage);
        NeoForge.EVENT_BUS.addListener(this::onWondersBangerExpired);
        NeoForge.EVENT_BUS.addListener(this::onFacesArmorPen);
        NeoForge.EVENT_BUS.addListener(this::onFeverArmorPen);
        NeoForge.EVENT_BUS.addListener(this::onFeverNearbyVulnerable);
        NeoForge.EVENT_BUS.addListener(this::onCarryAttack);
        NeoForge.EVENT_BUS.addListener(this::onCarryBangerExpired);
        NeoForge.EVENT_BUS.addListener(this::onHeartsSkyHealing);
        NeoForge.EVENT_BUS.addListener(this::onScheduledActionsTick);

        // Register the item to a creative tab
        modEventBus.addListener(this::addCreative);

        // Register our mod's ModConfigSpec so that FML can create and load the config file for us
        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    private void commonSetup(FMLCommonSetupEvent event) {
        // Some common setup code
        LOGGER.info("HELLO FROM COMMON SETUP");

        if (Config.LOG_DIRT_BLOCK.getAsBoolean()) {
            LOGGER.info("DIRT BLOCK >> {}", BuiltInRegistries.BLOCK.getKey(Blocks.DIRT));
        }

        LOGGER.info("{}{}", Config.MAGIC_NUMBER_INTRODUCTION.get(), Config.MAGIC_NUMBER.getAsInt());

        Config.ITEM_STRINGS.get().forEach((item) -> LOGGER.info("ITEM >> {}", item));
    }

    // Add the example block item to the building blocks tab
    private void addCreative(BuildCreativeModeTabContentsEvent event) {

    }

    public static int countCharmItems(net.minecraft.world.entity.player.Player player, Item item) {
        var inventoryOpt = top.theillusivec4.curios.api.CuriosApi.getCuriosInventory(player);
        if (inventoryOpt.isEmpty()) return 0;

        var handlerOpt = inventoryOpt.get().getStacksHandler("charm");
        if (handlerOpt.isEmpty()) return 0;

        var stacks = handlerOpt.get().getStacks();
        int count = 0;
        for (int i = 0; i < stacks.getSlots(); i++) {
            if (stacks.getStackInSlot(i).is(item)) {
                count++;
            }
        }
        return count;
    }

    public static float getCooldownReduction(Player player) {
        int crystalCount = countCharmItems(player, Moditems.Flowborn_Crystal.get());
        int meteorCount = countCharmItems(player, Moditems.Meteor.get());
        int codexCount = countCharmItems(player, Moditems.Sage_Codex.get());
        int armorCount = countCharmItems(player, Moditems.Swift_Armor.get());
        int targeCount = countCharmItems(player, Moditems.Frosthold_Targe.get());
        int shadowCount = countCharmItems(player, Moditems.Extreme_Shadow.get());
        int crimsonCount = countCharmItems(player, Moditems.Crimson_Shadow_Radiance.get());
        int pureSkyCount = countCharmItems(player, Moditems.Pure_Sky.get());
        int tormentCount = countCharmItems(player, Moditems.Axe_Of_Torment.get());
        int fellCount = countCharmItems(player, Moditems.Fell_The_Mighty.get());
        int splendorCount = countCharmItems(player, Moditems.Splendor.get());
        int blazingCount = countCharmItems(player, Moditems.Blazing_Dominator.get());
        int twilightCount = countCharmItems(player, Moditems.Twilight_Stream.get());
        int nightmareCount = countCharmItems(player, Moditems.Nightmares_Fang.get());
        int grailCount = countCharmItems(player, Moditems.Holy_Grail.get());
        int voidStaffCount = countCharmItems(player, Moditems.Void_Staff.get());
        int agonyCount = countCharmItems(player, Moditems.Mask_Of_Agony.get());
        int tomeCount = countCharmItems(player, Moditems.Tome_Of_Wisdom.get());
        int insatiableCount = countCharmItems(player, Moditems.Insatiable_Tome.get());
        int frostStaffCount = countCharmItems(player, Moditems.Frost_Staff.get());
        int frostImpactCount = countCharmItems(player, Moditems.Frost_Impact.get());
        int dawnlightCount = countCharmItems(player, Moditems.Dawnlight.get());
        int glacialCount = countCharmItems(player, Moditems.Glacial_Buckler.get());
        int sanctuaryCount = countCharmItems(player, Moditems.Sages_Sanctuary.get());
        int iceMarkCount = countCharmItems(player, Moditems.Ice_Mark_Grip.get());
        int crimsonRedemptionCount = countCharmItems(player, Moditems.Crimson_Shadow_Redemption.get());
        int crimsonWolfsprintCount = countCharmItems(player, Moditems.Crimson_Shadow_Wolfsprint.get());
        int runeSwordCount = countCharmItems(player, Moditems.Rune_Sword.get());
        int runeSwordStacks = getRuneSwordStacks(player);
        int greedsBiteCount = countCharmItems(player, Moditems.Greeds_Bite.get());
        int greedsBiteStacks = getGreedsBiteStacks(player);
        int giantsGripCount = countCharmItems(player, Moditems.Giants_Grip.get());
        int giantsGripStacks = getGiantsGripStacks(player);

        // Boots of Tranquility 在 feet 槽位，要单独统计
        int tranquilityCount = 0;
        var curiosOpt = CuriosApi.getCuriosInventory(player);
        if (!curiosOpt.isEmpty()) {
            var handlerOpt = curiosOpt.get().getStacksHandler("feet");
            if (!handlerOpt.isEmpty()) {
                var stacks = handlerOpt.get().getStacks();
                for (int i = 0; i < stacks.getSlots(); i++) {
                    if (stacks.getStackInSlot(i).is(Moditems.Boots_Of_Tranquility.get())) {
                        tranquilityCount++;
                    }
                }
            }
        }

        float reduction = crystalCount * 0.05f + meteorCount * 0.075f + codexCount * 0.075f + armorCount * 0.075f + targeCount * 0.075f
                + shadowCount * 0.09f
                + crimsonCount * 0.15f
                + pureSkyCount * 0.10f
                + tormentCount * 0.10f
                + fellCount * 0.05f
                + splendorCount * 0.075f
                + blazingCount * 0.12f
                + twilightCount * 0.10f
                + nightmareCount * 0.075f
                + grailCount * 0.15f
                + voidStaffCount * 0.05f
                + agonyCount * 0.075f
                + tomeCount * 0.10f
                + frostStaffCount * 0.075f
                + frostImpactCount * 0.075f
                + dawnlightCount * 0.10f
                + glacialCount * 0.20f
                + sanctuaryCount * 0.05f
                + iceMarkCount * 0.10f
                + runeSwordCount * 0.10f
                + runeSwordStacks * 0.002f
                + greedsBiteCount * 0.075f
                + greedsBiteStacks * 0.002f
                + giantsGripCount * 0.05f
                + giantsGripStacks * 0.002f
                + crimsonRedemptionCount * 0.15f
                + crimsonWolfsprintCount * 0.15f
                + tranquilityCount * 0.35f;

        // === 噬神转化：每 2% 吸血额外提供 1% 冷却缩减 ===
        if (insatiableCount > 0) {
            float totalLifesteal =
                            + countCharmItems(player, Moditems.Vampiric_Scythe.get()) * 0.08f
                            + countCharmItems(player, Moditems.Mystic_Page.get()) * 0.08f
                            + countCharmItems(player, Moditems.Bloodsoul.get()) * 0.12f
                            + countCharmItems(player, Moditems.Blood_Clan_Grimoire.get()) * 0.12f
                            + countCharmItems(player, Moditems.Mortal_Reminder.get()) * 0.20f
                            + countCharmItems(player, Moditems.Doomsday.get()) * 0.20f
                            + countCharmItems(player, Moditems.Bloodweeper.get()) * 0.50f
                            + countCharmItems(player, Moditems.Splendor.get()) * 0.12f
                            + insatiableCount * 0.24f;

            // 正义之手：基础 15%，血量 <50% 时 30%
            int handOfJusticeCount = countCharmItems(player, Moditems.Hand_Of_Justice.get());
            if (handOfJusticeCount > 0) {
                boolean lowHp = player.getHealth() < player.getMaxHealth() * 0.5f;
                totalLifesteal += handOfJusticeCount * (lowHp ? 0.30f : 0.15f);
            }

            // 饮血剑：20%
            totalLifesteal += countCharmItems(player, Moditems.Bloodthirster.get()) * 0.20f;

            // 光明版正义之手：基础 30%，血量 <50% 时 60%
            int radiantHandOfJusticeCount = countCharmItems(player, Moditems.Radiant_Hand_Of_Justice.get());
            if (radiantHandOfJusticeCount > 0) {
                boolean lowHp = player.getHealth() < player.getMaxHealth() * 0.5f;
                totalLifesteal += radiantHandOfJusticeCount * (lowHp ? 0.60f : 0.30f);
            }

            // 光明版饮血剑：40%
            totalLifesteal += countCharmItems(player, Moditems.Radiant_Bloodthirster.get()) * 0.40f;

            int steps = (int) Math.floor(totalLifesteal * 100f / 2f);
            reduction += steps * 0.01f;
        }

        return Math.min(reduction, 0.9f); // 最多减 90%
    }

    private static int getRuneSwordStacks(Player player) {
        var inventoryOpt = CuriosApi.getCuriosInventory(player);
        if (inventoryOpt.isEmpty()) return 0;
        var handlerOpt = inventoryOpt.get().getStacksHandler("charm");
        if (handlerOpt.isEmpty()) return 0;
        var stacks = handlerOpt.get().getStacks();
        int total = 0;
        for (int i = 0; i < stacks.getSlots(); i++) {
            var stack = stacks.getStackInSlot(i);
            if (stack.is(Moditems.Rune_Sword.get())) {
                total += stack.getOrDefault(ModDataComponents.KILL_STACKS.get(), 0);
            }
        }
        return total;
    }

    private static int getGreedsBiteStacks(Player player) {
        var inventoryOpt = CuriosApi.getCuriosInventory(player);
        if (inventoryOpt.isEmpty()) return 0;
        var handlerOpt = inventoryOpt.get().getStacksHandler("charm");
        if (handlerOpt.isEmpty()) return 0;
        var stacks = handlerOpt.get().getStacks();
        int total = 0;
        for (int i = 0; i < stacks.getSlots(); i++) {
            var stack = stacks.getStackInSlot(i);
            if (stack.is(Moditems.Greeds_Bite.get())) {
                total += stack.getOrDefault(ModDataComponents.KILL_STACKS.get(), 0);
            }
        }
        return total;
    }

    private static int getGiantsGripStacks(Player player) {
        var inventoryOpt = CuriosApi.getCuriosInventory(player);
        if (inventoryOpt.isEmpty()) return 0;
        var handlerOpt = inventoryOpt.get().getStacksHandler("charm");
        if (handlerOpt.isEmpty()) return 0;
        var stacks = handlerOpt.get().getStacks();
        int total = 0;
        for (int i = 0; i < stacks.getSlots(); i++) {
            var stack = stacks.getStackInSlot(i);
            if (stack.is(Moditems.Giants_Grip.get())) {
                total += stack.getOrDefault(ModDataComponents.KILL_STACKS.get(), 0);
            }
        }
        return total;
    }

    /**
     * 读取游戏规则：范围伤害是否允许打到玩家
     * @param level 当前世界
     * @return true = 允许伤害玩家；false = 跳过玩家
     */
    public static boolean isFriendlyFireEnabled(net.minecraft.world.level.Level level) {
        return level.getGameRules().getBoolean(ModGameRules.CHIMERA_FRIENDLY_FIRE);
    }

    /**
     * 计算暴击伤害倍率：无尽之刃 + 智剑连心 + 月色
     * 两个分支（原版跳跃暴击 / 模组暴击）共用，以后加新来源只改这里
     */
    public static float getCritDamageMultiplier(Player player, float chance) {
        float critMult = 1.5f;

        // 无尽被动：有 Eternity Blade 时，基础 +20%，每 2% 暴击率额外 +1%，上限 +50%
        if (countCharmItems(player, Moditems.Eternity_Blade.get()) > 0) {
            float bonus = Math.min(0.20f + (float) Math.floor(chance / 0.02f) * 0.01f, 0.5f);
            critMult = 1.5f + bonus;
        }

        // 智剑连心：+30%
        if (player.hasEffect(ModEffects.SOULSTEEL_SYNC)) {
            critMult += 0.30f;
        }

        // 月色：每级 +44%
        MobEffectInstance moonlight = player.getEffect(ModEffects.MOONLIGHT);
        if (moonlight != null) {
            critMult += 0.44f * (moonlight.getAmplifier() + 1);
        }

        // 调性合颂：佩戴者与其 5 格内队友 +20%
        if (isTonalResonanceNear(player)) {
            critMult += 0.20f;
        }

        // 【当品】：每层 +2.4%
        int pledge = bumpItemInt(player, Moditems.Fang_Of_Flare_Flaying.get(),
                ModDataComponents.PLEDGE_STACKS.get(), 0, 50);
        if (pledge > 0) {
            critMult += 0.024f * pledge;
        }

        // 【爵位】：暴击伤害 +72%
        if (player.hasEffect(ModEffects.PEERAGE)) {
            critMult += 0.72f;
        }

        // 长夜月·暴伤强化：+60%
        if (player.hasEffect(ModEffects.EVERNIGHT_CRIT_DMG)) {
            critMult += 0.60f;
        }

        // 长夜月·团队暴伤强化：+24%
        if (player.hasEffect(ModEffects.EVERNIGHT_TEAM_CRIT_DMG)) {
            critMult += 0.24f;
        }

        // 白厄·爆伤强化：+30%
        // Hearts 纷争: +200% crit damage while Vendetta
        if (hasLinkage(player, 3) && player.hasEffect(ModEffects.VENDETTA)) {
            critMult += 2.0f;
        }

        // Hearts 负世: stored crit bonus from Embers above 12
        if (player.hasEffect(ModEffects.KHASLANA)) {
            critMult += player.getPersistentData().getFloat("hearts_ruin_crit");
        }

        // Hearts: 岁月之诗 +12% of current crit damage
        if (countCharmItems(player, Moditems.Hearts_Gather_As_One.get()) > 0
                && (heartsFlags(player) & (1 << 11)) != 0) {
            critMult += critMult * 0.12f;
        }

        // 律法之诗：持有【军功】/【爵位】的角色暴击伤害 +30%
        if ((player.hasEffect(ModEffects.MILITARY_MERIT) || player.hasEffect(ModEffects.PEERAGE))
                && hasNearbyImperatorLinkage(player)) {
            critMult += 0.30f;
        }

        // 远坂凛·爆伤强化 +70%
        if (player.hasEffect(ModEffects.RIN_CRIT_DMG)) {
            critMult += 0.70f;
        }

        // Mem: Crit DMG Boost (stored value)
        if (player.hasEffect(ModEffects.MEM_CRIT_DMG)) {
            float memBonus = player.getPersistentData().getFloat("mem_crit_bonus");
            critMult += memBonus > 0.0f ? memBonus : 0.24f;
        }

        if (player.hasEffect(ModEffects.PHAINON_CRIT_DMG)) {
            critMult += 0.30f;
        }

        // 共赴灼热的远征：拓星视界 +80%，歼破 +200%
        if (player.hasEffect(ModEffects.STARBLAZER_VISIOSCAPE)) {
            critMult += 0.80f;
        }
        if (player.hasEffect(ModEffects.PROTOCOL_DECIMATION)) {
            critMult += 2.00f;
        }

        // 因果尽偿：无量忿怒 +60% 暴击伤害
        if (player.hasEffect(ModEffects.INFINITE_FURY)) {
            critMult += 0.60f;
        }

        // 与祂共演：好活当赏期间佩戴者与队友暴击伤害 +40%
        // 与祂共演：好活当赏期间，佩戴者与 5 格内队友暴击伤害 +40%
        boolean wondersBanger = false;

        if (countCharmItems(player, Moditems.Wonders_Them.get()) > 0
                && player.hasEffect(ModEffects.CERTIFIED_BANGER)) {
            wondersBanger = true;
        } else if (player.level().isClientSide()) {
            wondersBanger = com.xiaoleikt.chimera.client.AuraFlagCache.has(
                    player.getId(), AuraFlags.WONDERS_CRIT_DAMAGE);
        } else {
            for (Player owner : player.level().getEntitiesOfClass(
                    Player.class, player.getBoundingBox().inflate(5.0))) {
                if (countCharmItems(owner, Moditems.Wonders_Them.get()) == 0) continue;
                if (!owner.hasEffect(ModEffects.CERTIFIED_BANGER)) continue;
                if (player.distanceToSqr(owner) > 25.0) continue;
                if (!isAllyAttacker(owner, player)) continue;

                wondersBanger = true;
                break;
            }
        }

        if (wondersBanger) {
            critMult += 0.40f;
        }

        // 有我在：暴击率溢出部分转为暴击伤害（每点 +0.80%）
        int carryMmrDmg = bumpItemInt(player, Moditems.Carry_Win.get(),
                ModDataComponents.HIDDEN_MMR.get(), 0, 300);
        if (carryMmrDmg > 0) {
            float chanceNoCarry = chance - carryMmrDmg * 0.004f;
            int pointsToCap = (int) Math.ceil(Math.max(0.0f, 1.0f - chanceNoCarry) / 0.004f);
            int overflow = Math.max(0, carryMmrDmg - pointsToCap);
            if (overflow > 0) {
                critMult += overflow * 0.008f;
            }
        }

        return critMult;
    }

    /** 玩家是否在某个"调性合颂"佩戴者的 5 格内（自己戴也算） */
    private static boolean isTonalResonanceNear(Player player) {
        if (countCharmItems(player, Moditems.Tonal_Resonance.get()) > 0) return true;

        for (Player owner : player.level().getEntitiesOfClass(
                Player.class, player.getBoundingBox().inflate(5.0))) {
            if (owner == player) continue;
            if (countCharmItems(owner, Moditems.Tonal_Resonance.get()) == 0) continue;
            if (player.distanceToSqr(owner) > 25.0) continue;
            if (!getAllies(owner, 5.0).contains(player)) continue;

            notifyAllyBenefit(owner, player);
            return true;
        }
        return false;
    }

    // You can use SubscribeEvent and let the Event Bus discover methods to call
    private void onCriticalHit(net.neoforged.neoforge.event.entity.player.CriticalHitEvent event) {
        var player = event.getEntity();
        float chance = getCritChance(player);

        // ===== 分支 1：原版跳跃暴击 =====
        // 已经暴击了，不用再掷骰子；只把暴击伤害加成叠上去
        if (event.isVanillaCritical()) {
            event.setDamageMultiplier(getCritDamageMultiplier(player, chance));
            return;
        }

        // ===== 分支 2：模组自己的暴击判定（站桩/走位攻击）=====
        if (chance <= 0) return;

        if (player.getRandom().nextFloat() < chance) {
            event.setCriticalHit(true);
            event.setDamageMultiplier(getCritDamageMultiplier(player, chance));
        }
    }

    private void onLivingDamagePost(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        var source = event.getSource();
        if (!(source.getEntity() instanceof net.minecraft.world.entity.player.Player player)) return;
        if (source.getEntity() == event.getEntity()) return;

        int scytheCount = countCharmItems(player, Moditems.Vampiric_Scythe.get());
        int pageCount = countCharmItems(player, Moditems.Mystic_Page.get());
        int bloodsoulCount = countCharmItems(player, Moditems.Bloodsoul.get());
        int grimoireCount = countCharmItems(player, Moditems.Blood_Clan_Grimoire.get());
        int mortalCount = countCharmItems(player, Moditems.Mortal_Reminder.get());
        int doomsdayCount = countCharmItems(player, Moditems.Doomsday.get());
        int bloodweeperCount = countCharmItems(player, Moditems.Bloodweeper.get());
        int splendorCount = countCharmItems(player, Moditems.Splendor.get());
        int insatiableCount = countCharmItems(player, Moditems.Insatiable_Tome.get());
        int handOfJusticeCount = countCharmItems(player, Moditems.Hand_Of_Justice.get());
        int bloodthirsterCount = countCharmItems(player, Moditems.Bloodthirster.get());
        int radiantHandOfJusticeCount = countCharmItems(player, Moditems.Radiant_Hand_Of_Justice.get());
        int radiantBloodthirsterCount = countCharmItems(player, Moditems.Radiant_Bloodthirster.get());

        float lifestealPercent = scytheCount * 0.08f + pageCount * 0.08f + bloodsoulCount * 0.12f + grimoireCount * 0.12f + mortalCount * 0.20f + doomsdayCount * 0.20f + bloodweeperCount * 0.50f + splendorCount * 0.12f + insatiableCount * 0.24f
                + bloodthirsterCount * 0.20f + radiantBloodthirsterCount * 0.40f;

        // 正义之手：基础 15% 吸血；生命值 < 50% 时翻倍 → 30%
        if (handOfJusticeCount > 0) {
            boolean lowHp = player.getHealth() < player.getMaxHealth() * 0.5f;
            float perItem = lowHp ? 0.30f : 0.15f;
            lifestealPercent += handOfJusticeCount * perItem;
        }

        // 光明版正义之手：基础 30% 吸血；生命值 < 50% 时翻倍 → 60%
        if (radiantHandOfJusticeCount > 0) {
            boolean lowHp = player.getHealth() < player.getMaxHealth() * 0.5f;
            float perItem = lowHp ? 0.60f : 0.30f;
            lifestealPercent += radiantHandOfJusticeCount * perItem;
        }

        if (lifestealPercent <= 0) return;

        float healAmount = event.getNewDamage() * lifestealPercent;
        if (healAmount > 0) {
            player.heal(healAmount);
        }
    }

    private void onCurioEquip(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return;
        if (player.tickCount % 20 != 0) return; // 每秒检查一次

        var curiosOpt = CuriosApi.getCuriosInventory(player);
        if (curiosOpt.isEmpty()) return;

        var handlerOpt = curiosOpt.get().getStacksHandler("charm");
        if (handlerOpt.isEmpty()) return;

        var stacks = handlerOpt.get().getStacks();
        int count = 0;
        boolean foundFirst = false;

        for (int i = 0; i < stacks.getSlots(); i++) {
            ItemStack stack = stacks.getStackInSlot(i);
            if (stack.is(Moditems.Famous_Blade_Siming.get())) {
                count++;
                if (!foundFirst) {
                    foundFirst = true;
                } else {
                    player.drop(stack.copy(), false);
                    stacks.setStackInSlot(i, ItemStack.EMPTY);
                }
            }
        }
    }

    private void onLivingDamage(net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent event) {
        if (!(event.getEntity() instanceof Player player)) return;
        if (player.level().isClientSide()) return;

        // 检查伤害是否为致命伤害
        if (player.getHealth() - event.getAmount() > 0) return;

        // 检查是否佩戴了 Famous Blade Siming
        var curiosOpt = CuriosApi.getCuriosInventory(player);
        if (curiosOpt.isEmpty()) return;

        var handlerOpt = curiosOpt.get().getStacksHandler("charm");
        if (handlerOpt.isEmpty()) return;

        var stacks = handlerOpt.get().getStacks();
        boolean hasItem = false;
        for (int i = 0; i < stacks.getSlots(); i++) {
            if (stacks.getStackInSlot(i).is(Moditems.Famous_Blade_Siming.get())) {
                hasItem = true;
                break;
            }
        }
        if (!hasItem) return;

        // 检查冷却
        long currentTime = player.level().getGameTime();
        long lastTrigger = player.getPersistentData().getLong("famous_blade_cooldown");
        int lastDuration = player.getPersistentData().getInt("famous_blade_cooldown_duration");
        if (lastDuration == 0) lastDuration = 2400; // 默认 120 秒
        if (currentTime - lastTrigger < lastDuration) return;

        // 取消伤害，设置生命值
        // 取消伤害，设置生命值为1
        event.setCanceled(true);
        player.setHealth(1.0F);

        // 1. 计算实际冷却时间（应用冷却缩减）
        float reduction = getCooldownReduction(player);
        int actualCooldown = (int) (2400 * (1.0f - reduction));

        // 2. 添加原版冷却（用于显示遮罩）
        player.getCooldowns().addCooldown(Moditems.Famous_Blade_Siming.get(), actualCooldown);

        // 3. 记录冷却时间和本次冷却时长（用于技能逻辑判断）
        player.getPersistentData().putLong("famous_blade_cooldown", currentTime);
        player.getPersistentData().putInt("famous_blade_cooldown_duration", actualCooldown);

        // 添加抗性提升 + 移速效果
        player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 60, 4, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));
        player.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 60, 2, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));

        // === 1. 生成蓝白色粒子效果（替换原来的图腾动画） ===
        if (player.level() instanceof ServerLevel serverLevel) {
            // 蓝白色 dust 粒子，颜色为蓝色 (0.0, 0.2, 0.8)，大小为 1.0
            serverLevel.sendParticles(
                    new DustParticleOptions(new Vector3f(0.0f, 0.2f, 0.8f), 1.0f),
                    player.getX(), player.getY() + 1.0, player.getZ(), // 位置：玩家胸部高度
                    60,    // 粒子数量
                    0.5, 0.5, 0.5, // 扩散范围
                    0.05   // 速度
            );
            // 再叠一层白色 dust 粒子，增加层次感
            serverLevel.sendParticles(
                    new DustParticleOptions(new Vector3f(1.0f, 1.0f, 1.0f), 0.8f),
                    player.getX(), player.getY() + 1.0, player.getZ(),
                    30,
                    0.3, 0.3, 0.3,
                    0.02
            );
        }

        // === 2. 播放音效（保留原版图腾音效） ===
        player.level().playSound(null, player.getX(), player.getY(), player.getZ(),
                SoundEvents.ANVIL_PLACE, SoundSource.PLAYERS, 1.0F, 1.0F);
    }

    private void onHuntingHit(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        var source = event.getSource();
        if (!(source.getEntity() instanceof Player player)) return;
        if (source.getEntity() == event.getEntity()) return;

        // 检查是否装备了 Hunting Knife（1点/秒）
        int knifeCount = countCharmItems(player, Moditems.Hunting_Knife.get());
        if (knifeCount > 0) {
            if (event.getEntity() instanceof net.minecraft.world.entity.LivingEntity target) {
                target.addEffect(new MobEffectInstance(ModEffects.HUNTING, 40, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));
            }
        }

        // Rune Sword 的狩猎效果（3点/秒）
        int runeCount = countCharmItems(player, Moditems.Rune_Sword.get());
        if (runeCount > 0) {
            if (event.getEntity() instanceof net.minecraft.world.entity.LivingEntity target) {
                target.addEffect(new MobEffectInstance(ModEffects.CHASING_HUNTING, 40, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));
            }
        }

        // Greed's Bite 的狩猎效果（4点/秒）
        int greedCount = countCharmItems(player, Moditems.Greeds_Bite.get());
        if (greedCount > 0) {
            if (event.getEntity() instanceof net.minecraft.world.entity.LivingEntity target) {
                target.addEffect(new MobEffectInstance(ModEffects.GREED_HUNTING, 40, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));
            }
        }

        // Giant's Grip 的狩猎效果（3点/秒）
        int giantCount = countCharmItems(player, Moditems.Giants_Grip.get());
        if (giantCount > 0) {
            if (event.getEntity() instanceof net.minecraft.world.entity.LivingEntity target) {
                target.addEffect(new MobEffectInstance(ModEffects.CHASING_HUNTING, 40, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));
            }
        }
    }

    private void onHuntedAttack(net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent event) {
        var source = event.getSource();
        if (!(source.getEntity() instanceof net.minecraft.world.entity.LivingEntity attacker)) return;

        if (attacker.hasEffect(ModEffects.HUNTING)
                || attacker.hasEffect(ModEffects.GUERRILLA_HUNTING)
                || attacker.hasEffect(ModEffects.CHASING_HUNTING)
                || attacker.hasEffect(ModEffects.GREED_HUNTING)) {
            event.setAmount(event.getAmount() * 0.75f);
        }
    }

    private void onExperienceDrop(net.neoforged.neoforge.event.entity.living.LivingExperienceDropEvent event) {
        Player player = event.getEntity() instanceof net.minecraft.world.entity.LivingEntity living
                ? living.getKillCredit() instanceof Player p ? p : null
                : null;
        if (player == null) return;

        int count = countCharmItems(player, Moditems.Hunting_Knife.get())
                + countCharmItems(player, Moditems.Guerrilla_Machete.get())
                + countCharmItems(player, Moditems.Chasing_Blade.get())
                + countCharmItems(player, Moditems.Patrol_Axe.get())
                + countCharmItems(player, Moditems.Rune_Sword.get())
                + countCharmItems(player, Moditems.Greeds_Bite.get())
                + countCharmItems(player, Moditems.Giants_Grip.get());
        if (count == 0) return;

        event.setDroppedExperience((int) (event.getOriginalExperience() * 1.5f));
    }

    private void onBootsDamageReduction(net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent event) {
        if (!(event.getEntity() instanceof Player player)) return;
        if (player.level().isClientSide()) return;

        // 检查 feet 槽位里有没有 Boots of Fortitude
        var curiosOpt = CuriosApi.getCuriosInventory(player);
        if (curiosOpt.isEmpty()) return;

        var handlerOpt = curiosOpt.get().getStacksHandler("feet");
        if (handlerOpt.isEmpty()) return;

        var stacks = handlerOpt.get().getStacks();
        boolean hasBoots = false;
        for (int i = 0; i < stacks.getSlots(); i++) {
            if (stacks.getStackInSlot(i).is(Moditems.Boots_Of_Fortitude.get())) {
                hasBoots = true;
                break;
            }
        }
        if (!hasBoots) return;

        // 减伤 12%
        event.setAmount(event.getAmount() * 0.88f);
    }

    private void onKnowledgeGemTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return;

        int count = countCharmItems(player, Moditems.Knowledge_Gem.get())
                + countCharmItems(player, Moditems.Honor_Guard.get())
                + countCharmItems(player, Moditems.Extreme_Shadow.get())
                + countCharmItems(player, Moditems.Crimson_Shadow_Radiance.get())
                + countCharmItems(player, Moditems.Crimson_Shadow_Redemption.get())
                + countCharmItems(player, Moditems.Crimson_Shadow_Wolfsprint.get());
        if (count == 0) return;

        // 每 3 秒（60 ticks）给 5 经验
        if (player.tickCount != 0 && player.tickCount % 60 == 0) {
            player.giveExperiencePoints(5 * count);
        }

        // 每 5 秒（100 ticks）给金粒（普通饰品 1 个，高级饰品 额外 2 个）
        if (player.tickCount != 0 && player.tickCount % 100 == 0) {
            int vanillaCount = countCharmItems(player, Moditems.Knowledge_Gem.get())
                    + countCharmItems(player, Moditems.Honor_Guard.get())
                    + countCharmItems(player, Moditems.Extreme_Shadow.get());
            int crimsonCount = countCharmItems(player, Moditems.Crimson_Shadow_Radiance.get())
                    + countCharmItems(player, Moditems.Crimson_Shadow_Redemption.get())
                    + countCharmItems(player, Moditems.Crimson_Shadow_Wolfsprint.get());
            int total = vanillaCount + crimsonCount * 2;
            if (total > 0) {
                player.addItem(new net.minecraft.world.item.ItemStack(
                        net.minecraft.world.item.Items.GOLD_NUGGET, total));
            }
        }
    }

    private void onPlayerRespawn(net.neoforged.neoforge.event.entity.player.PlayerEvent.PlayerRespawnEvent event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return;

        // 标记：复活后需要延迟回血
        player.getPersistentData().putInt("chimera_respawn_heal_delay", 1);
    }

    private void onPlayerTickRespawnHeal(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return;

        int delay = player.getPersistentData().getInt("chimera_respawn_heal_delay");
        if (delay <= 0) return;

        delay--;
        if (delay <= 0) {
            // 延迟结束，回满血
            player.getPersistentData().remove("chimera_respawn_heal_delay");
            player.setHealth(player.getMaxHealth());
        } else {
            player.getPersistentData().putInt("chimera_respawn_heal_delay", delay);
        }
    }

    private void onPlayerLogout(net.neoforged.neoforge.event.entity.player.PlayerEvent.PlayerLoggedOutEvent event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return;

        // 保存退出时的血量
        player.getPersistentData().putFloat("chimera_saved_health", player.getHealth());
    }

    private void onPlayerLogin(net.neoforged.neoforge.event.entity.player.PlayerEvent.PlayerLoggedInEvent event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return;

        // 读取之前保存的血量（如果没保存过，就用当前血量）
        float savedHealth = player.getPersistentData().getFloat("chimera_saved_health");

        // 延迟恢复，等 Curios 属性挂载完成
        if (player.level() instanceof ServerLevel serverLevel) {
            if (savedHealth > 0) {
                // 用 tick 计数器，1 tick 后恢复
                player.getPersistentData().putFloat("chimera_pending_health", savedHealth);
                player.getPersistentData().putInt("chimera_login_heal_delay", 1);
            }
        }
    }

    private void onPlayerTickLoginHeal(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return;

        int delay = player.getPersistentData().getInt("chimera_login_heal_delay");
        if (delay <= 0) return;

        delay--;
        if (delay <= 0) {
            float pendingHealth = player.getPersistentData().getFloat("chimera_pending_health");
            if (pendingHealth > 0) {
                float maxHealth = player.getMaxHealth();
                player.setHealth(Math.min(pendingHealth, maxHealth));
            }
            player.getPersistentData().remove("chimera_login_heal_delay");
            player.getPersistentData().remove("chimera_pending_health");
        } else {
            player.getPersistentData().putInt("chimera_login_heal_delay", delay);
        }
    }

    private void onBootsOfResistanceTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return;
        if (player.tickCount % 20 != 0) return; // 每秒检查一次

        var toughnessAttr = player.getAttribute(net.minecraft.world.entity.ai.attributes.Attributes.ARMOR_TOUGHNESS);
        if (toughnessAttr == null) return;

        net.minecraft.resources.ResourceLocation passiveId =
                net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(MOD_ID, "boots_of_resistance_passive");

        // 1. 先移除旧的被动修饰符（避免循环叠加）
        toughnessAttr.removeModifier(passiveId);

        // 2. 检查玩家 feet 槽里有没有 Boots of Resistance
        boolean hasBoots = false;
        var curiosOpt = CuriosApi.getCuriosInventory(player);
        if (!curiosOpt.isEmpty()) {
            var handlerOpt = curiosOpt.get().getStacksHandler("feet");
            if (!handlerOpt.isEmpty()) {
                var stacks = handlerOpt.get().getStacks();
                for (int i = 0; i < stacks.getSlots(); i++) {
                    if (stacks.getStackInSlot(i).is(Moditems.Boots_Of_Resistance.get())) {
                        hasBoots = true;
                        break;
                    }
                }
            }
        }

        if (!hasBoots) return;

        // 3. 读取当前护甲韧性（被动已移除，所以不包含被动自身贡献）
        double currentToughness = toughnessAttr.getValue();
        double bonus = currentToughness * 0.25;

        // 4. 添加新的被动修饰符
        if (bonus > 0) {
            toughnessAttr.addTransientModifier(new AttributeModifier(
                    passiveId,
                    bonus,
                    AttributeModifier.Operation.ADD_VALUE
            ));
        }
    }

    private void onBootsOfTheArcaneTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return;

        // 检查 feet 槽里有没有 Boots of the Arcane
        var curiosOpt = CuriosApi.getCuriosInventory(player);
        if (curiosOpt.isEmpty()) return;

        var handlerOpt = curiosOpt.get().getStacksHandler("feet");
        if (handlerOpt.isEmpty()) return;

        var stacks = handlerOpt.get().getStacks();
        boolean hasBoots = false;
        for (int i = 0; i < stacks.getSlots(); i++) {
            if (stacks.getStackInSlot(i).is(Moditems.Boots_Of_The_Arcane.get())) {
                hasBoots = true;
                break;
            }
        }
        if (!hasBoots) return;

        // 每秒（20 tick）回复 10 点饱食度
        if (player.tickCount % 20 == 0) {
            restoreFood(player, 10);
        }
    }

    private void onRapidBootsAttack(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        var source = event.getSource();
        if (!(source.getEntity() instanceof Player player)) return;
        if (source.getEntity() == event.getEntity()) return;

        // 检查 feet 槽位里有没有 Rapid Boots
        var curiosOpt = CuriosApi.getCuriosInventory(player);
        if (curiosOpt.isEmpty()) return;

        var handlerOpt = curiosOpt.get().getStacksHandler("feet");
        if (handlerOpt.isEmpty()) return;

        var stacks = handlerOpt.get().getStacks();
        boolean hasBoots = false;
        for (int i = 0; i < stacks.getSlots(); i++) {
            if (stacks.getStackInSlot(i).is(Moditems.Rapid_Boots.get())) {
                hasBoots = true;
                break;
            }
        }
        if (!hasBoots) return;

        // 每次攻击恢复 6 点生命
        player.heal(6.0F);
    }

    private void onBootsOfDeftnessTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return;

        // 1. 检查 feet 槽里有没有 Boots of Deftness
        boolean hasBoots = false;
        var curiosOpt = CuriosApi.getCuriosInventory(player);
        if (!curiosOpt.isEmpty()) {
            var handlerOpt = curiosOpt.get().getStacksHandler("feet");
            if (!handlerOpt.isEmpty()) {
                var stacks = handlerOpt.get().getStacks();
                for (int i = 0; i < stacks.getSlots(); i++) {
                    if (stacks.getStackInSlot(i).is(Moditems.Boots_Of_Deftness.get())) {
                        hasBoots = true;
                        break;
                    }
                }
            }
        }

        var speedAttr = player.getAttribute(net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED);
        if (speedAttr == null) return;

        net.minecraft.resources.ResourceLocation passiveId =
                net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(MOD_ID, "boots_of_deftness_passive");

        // 没穿靴子 → 清空状态
        if (!hasBoots) {
            speedAttr.removeModifier(passiveId);
            player.getPersistentData().putInt("chimera_deftness_sprint_ticks", 0);
            player.getPersistentData().putBoolean("chimera_deftness_active", false);
            return;
        }

        // 2. 检查玩家是否在疾跑
        boolean isSprinting = player.isSprinting();
        int sprintTicks = player.getPersistentData().getInt("chimera_deftness_sprint_ticks");
        boolean currentlyActive = player.getPersistentData().getBoolean("chimera_deftness_active");

        if (isSprinting) {
            sprintTicks++;
        } else {
            // 停止疾跑 → 重置
            sprintTicks = 0;
            if (currentlyActive) {
                speedAttr.removeModifier(passiveId);
                currentlyActive = false;
                player.getPersistentData().putBoolean("chimera_deftness_active", false);
            }
        }

        // 3. 疾跑满 3 秒（60 tick）→ 激活被动
        if (sprintTicks >= 60 && !currentlyActive) {
            speedAttr.addTransientModifier(new AttributeModifier(
                    passiveId,
                    0.35,
                    AttributeModifier.Operation.ADD_MULTIPLIED_BASE
            ));
            currentlyActive = true;
            player.getPersistentData().putBoolean("chimera_deftness_active", true);
        }

        // 4. 激活时脚下生成黄色粒子
        if (currentlyActive && player.level() instanceof ServerLevel serverLevel) {
            // 每 3 tick 生成一次（性能考虑）
            if (player.tickCount % 3 == 0) {
                serverLevel.sendParticles(
                        new DustParticleOptions(new Vector3f(1.0f, 1.0f, 0.0f), 1.0f),
                        player.getX(), player.getY() + 0.1, player.getZ(),
                        8,      // 数量
                        0.3, 0.05, 0.3,  // 扩散
                        0.02    // 速度
                );
            }
        }

        player.getPersistentData().putInt("chimera_deftness_sprint_ticks", sprintTicks);
    }

    private void onGuerrillaMacheteHit(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        var source = event.getSource();
        if (!(source.getEntity() instanceof Player player)) return;
        if (source.getEntity() == event.getEntity()) return;

        int count = countCharmItems(player, Moditems.Guerrilla_Machete.get())
                + countCharmItems(player, Moditems.Patrol_Axe.get());
        if (count == 0) return;

        if (event.getEntity() instanceof net.minecraft.world.entity.LivingEntity target) {
            target.addEffect(new MobEffectInstance(ModEffects.GUERRILLA_HUNTING, 40, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));
        }
    }

    private void onGuerrillaMacheteKill(net.neoforged.neoforge.event.entity.living.LivingDeathEvent event) {
        var dead = event.getEntity();
        if (dead.level().isClientSide()) return;
        if (!(dead.level() instanceof ServerLevel serverLevel)) return;

        var killer = dead.getKillCredit();
        if (killer == null) return;

        for (ServerPlayer player : serverLevel.getServer().getPlayerList().getPlayers()) {
            if (player.level() != dead.level()) continue;

            boolean shouldReward = false;
            if (player == killer) {
                shouldReward = true;
            } else if (killer instanceof Player && player.distanceTo(killer) <= 3.0) {
                shouldReward = true;
            }
            if (!shouldReward) continue;

            var curiosOpt = CuriosApi.getCuriosInventory(player);
            if (curiosOpt.isEmpty()) continue;
            var handlerOpt = curiosOpt.get().getStacksHandler("charm");
            if (handlerOpt.isEmpty()) continue;

            var stacks = handlerOpt.get().getStacks();
            for (int i = 0; i < stacks.getSlots(); i++) {
                var stack = stacks.getStackInSlot(i);
                boolean is25Layer = stack.is(Moditems.Rune_Sword.get())
                        || stack.is(Moditems.Greeds_Bite.get())
                        || stack.is(Moditems.Giants_Grip.get());
                boolean isOtherHunter = stack.is(Moditems.Guerrilla_Machete.get())
                        || stack.is(Moditems.Chasing_Blade.get())
                        || stack.is(Moditems.Patrol_Axe.get());

                if (is25Layer || isOtherHunter) {
                    int current = stack.getOrDefault(ModDataComponents.KILL_STACKS.get(), 0);
                    int max = is25Layer ? 25 : 15;
                    if (current < max) {
                        stack.set(ModDataComponents.KILL_STACKS.get(), current + 1);
                    }
                }
            }
        }
    }

    private void onChasingBladeHit(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        var source = event.getSource();
        if (!(source.getEntity() instanceof Player player)) return;
        if (source.getEntity() == event.getEntity()) return;

        int count = countCharmItems(player, Moditems.Chasing_Blade.get());
        if (count == 0) return;

        if (event.getEntity() instanceof net.minecraft.world.entity.LivingEntity target) {
            target.addEffect(new MobEffectInstance(ModEffects.CHASING_HUNTING, 40, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));
        }
    }

    private void onHonorGuardTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return;

        int count = countCharmItems(player, Moditems.Honor_Guard.get());
        if (count == 0) return;

        // 每 5 秒（100 tick）触发一次
        if (player.tickCount == 0 || player.tickCount % 100 != 0) return;

        // 治疗自己：最大生命值的 0.4%（每个饰品独立触发）
        float selfHeal = player.getMaxHealth() * 0.004f * count;
        if (selfHeal > 0) {
            player.heal(selfHeal);
        }

        // 治疗 3 格内的友方（玩家 + 自己驯服的生物）：佩戴者最大生命值的 0.2%
        float allyHeal = player.getMaxHealth() * 0.002f * count;
        if (allyHeal > 0) {
            for (var ally : getAllies(player, 3.0)) {
                if (ally != player) {
                    ally.heal(allyHeal);
                }
            }
        }
    }

    private void onExtremeShadowTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return;

        int count = countCharmItems(player, Moditems.Extreme_Shadow.get());
        if (count == 0) return;

        // 每 5 秒（100 tick）触发一次
        if (player.tickCount == 0 || player.tickCount % 100 != 0) return;

        // 1. 自己恢复 10 点饱食度
        restoreFood(player, 10);

        // 2. 3 格内友方（玩家 + 自己驯服的生物）：玩家回 5 点饱食度，全体获得 10 秒速度 II
        for (var ally : getAllies(player, 3.0)) {
            if (ally == player) continue;

            if (ally instanceof Player p) {
                restoreFood(p, 5);
            }

            // 速度 II 持续 10 秒 = 200 tick
            ally.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 200, 1, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()), player);
        }
    }

    private void onCrimsonShadowTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return;

        int count = countCharmItems(player, Moditems.Crimson_Shadow_Radiance.get());
        if (count == 0) return;

        // 每 5 秒（100 tick）触发一次
        if (player.tickCount == 0 || player.tickCount % 100 != 0) return;

        // 1. 自己恢复 15 点饱食度
        restoreFood(player, 15);

        // 2. 3 格内友方（玩家 + 自己驯服的生物）：玩家回 7 点饱食度，全体获得速度 IV + 抗性 I
        for (var ally : getAllies(player, 3.0)) {
            if (ally == player) continue;

            if (ally instanceof Player p) {
                restoreFood(p, 7);
            }

            // 速度 IV 持续 10 秒（amplifier = 3）
            ally.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 200, 3, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()), player);
            // 抗性提升 I 持续 10 秒（amplifier = 0）
            ally.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 200, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()), player);
        }
    }

    private void onArmorPenetrationHit(net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent event) {
        if (event.getSource().is(net.minecraft.tags.DamageTypeTags.BYPASSES_ARMOR)) return;   // 真实伤害不需要穿透补偿
        if (!(event.getSource().getEntity() instanceof Player player)) return;
        if (!(event.getEntity() instanceof net.minecraft.world.entity.LivingEntity target)) return;

        int starbreakerCount = countCharmItems(player, Moditems.Starbreaker.get());
        int daybreakerCount = countCharmItems(player, Moditems.Daybreaker_Of_Virtue.get());
        int voidStaffCount = countCharmItems(player, Moditems.Void_Staff.get());
        int breakthroughCount = countCharmItems(player, Moditems.Breakthrough_Robe.get());

        // === 百分比穿透（取最高，不叠加） ===
        float percentPen = 0f;
        if (starbreakerCount > 0 || daybreakerCount > 0) percentPen = 0.30f;
        if (voidStaffCount > 0) percentPen = Math.max(percentPen, 0.45f);

        // === 固定点数穿透（破茧之衣的净魔） ===
        // 数值 = 玩家最大生命值 × 3%，上限 150（每个独立）
        float flatPen = 0f;
        if (breakthroughCount > 0) {
            double maxHp = player.getMaxHealth();
            flatPen = (float) (Math.min(maxHp * 0.03, 150.0) * breakthroughCount);
        }

        if (percentPen <= 0 && flatPen <= 0) return;

        double armor = target.getAttributeValue(net.minecraft.world.entity.ai.attributes.Attributes.ARMOR);
        if (armor <= 0) return;

        double toughness = target.getAttributeValue(net.minecraft.world.entity.ai.attributes.Attributes.ARMOR_TOUGHNESS);
        float originalDamage = event.getAmount();

        // 先百分比削减，再减去固定点数
        float newArmor = (float) armor;
        newArmor *= (1.0f - percentPen);
        newArmor = Math.max(0, newArmor - flatPen);

        float targetAfter = net.minecraft.world.damagesource.CombatRules.getDamageAfterAbsorb(
                target, originalDamage, event.getSource(), newArmor, (float) toughness);

        float solved = solveOriginalDamage(target, event.getSource(), targetAfter, (float) armor, (float) toughness);
        event.setAmount(solved);
    }

    private void onDemonsbaneTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return;
        if (player.tickCount % 20 != 0) return; // 每秒重算一次

        var toughnessAttr = player.getAttribute(net.minecraft.world.entity.ai.attributes.Attributes.ARMOR_TOUGHNESS);
        if (toughnessAttr == null) return;

        net.minecraft.resources.ResourceLocation passiveId =
                net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(MOD_ID, "demonsbane_passive");

        // 1. 先移除旧的被动修饰符，避免叠加
        toughnessAttr.removeModifier(passiveId);

        // 2. 检查玩家 charm 槽里有没有 Demonsbane
        boolean hasItem = false;
        var curiosOpt = CuriosApi.getCuriosInventory(player);
        if (!curiosOpt.isEmpty()) {
            var handlerOpt = curiosOpt.get().getStacksHandler("charm");
            if (!handlerOpt.isEmpty()) {
                var stacks = handlerOpt.get().getStacks();
                for (int i = 0; i < stacks.getSlots(); i++) {
                    if (stacks.getStackInSlot(i).is(Moditems.Demonsbane.get())) {
                        hasItem = true;
                        break;
                    }
                }
            }
        }
        if (!hasItem) return;

        // 3. 读取当前攻击力（此时被动已移除，读的是基础攻击力）
        double currentAttack = player.getAttributeValue(net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE);
        double bonus = Math.min(currentAttack * 0.5, 250.0);

        // 4. 挂载被动修饰符
        if (bonus > 0) {
            toughnessAttr.addTransientModifier(new AttributeModifier(
                    passiveId,
                    bonus,
                    AttributeModifier.Operation.ADD_VALUE
            ));
        }
    }

    private void onDeepfrostSiegeHit(net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent event) {
        var source = event.getSource();
        if (!(source.getEntity() instanceof Player player)) return;
        if (source.getEntity() == event.getEntity()) return;
        if (!(event.getEntity() instanceof net.minecraft.world.entity.LivingEntity target)) return;

        int count = countCharmItems(player, Moditems.Deepfrost_Siege.get());
        if (count == 0) return;

        // 被动-寒霜：20% 减速持续 3 秒（用缓慢 I 近似）
        target.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 60, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));

        // 被动-冻伤：额外 45% 攻击力伤害，3 秒冷却
        if (!player.getCooldowns().isOnCooldown(Moditems.Deepfrost_Siege.get())) {
            player.getCooldowns().addCooldown(Moditems.Deepfrost_Siege.get(), 60);

            float bonusDamage = (float) (player.getAttributeValue(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE) * 0.45);
            event.setAmount(event.getAmount() + bonusDamage);
        }
    }

    private void onLivingHeal(net.neoforged.neoforge.event.entity.living.LivingHealEvent event) {
        // 1. 重伤效果：降低 40% 回血量
        if (event.getEntity().hasEffect(ModEffects.GRIEVOUS_WOUNDS)) {
            event.setAmount(event.getAmount() * 0.6f);
        }

        // 2. 凤凰之眼-血统：损失生命值越多，回血/吸血越强
        if (event.getEntity() instanceof Player player) {
            int count = countCharmItems(player, Moditems.Eye_Of_The_Phoenix.get());
            if (count > 0) {
                float maxHp = player.getMaxHealth();
                if (maxHp > 0) {
                    float missingRatio = 1.0f - (player.getHealth() / maxHp);
                    if (missingRatio < 0) missingRatio = 0;
                    if (missingRatio > 1) missingRatio = 1;

                    // 每损失 10% 生命值 → +6.5%
                    int steps = (int) Math.floor(missingRatio * 10f);
                    if (steps > 0) {
                        float bonus = steps * 0.065f * count;
                        event.setAmount(event.getAmount() * (1.0f + bonus));
                    }
                }
            }
        }
    }

    private void onMortalReminderTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return;
        if (player.tickCount % 10 != 0) return; // 每 0.5 秒检查一次

        int count = countCharmItems(player, Moditems.Mortal_Reminder.get());
        if (count == 0) return;

        // 检查是否低于 40% 生命
        float health = player.getHealth();
        float maxHealth = player.getMaxHealth();
        if (health >= maxHealth * 0.4f) return;

        // 检查冷却
        if (player.getCooldowns().isOnCooldown(Moditems.Mortal_Reminder.get())) return;

        // 治疗：11.5 + 4% 最大生命值 × 数量
        float healAmount = (11.5f + maxHealth * 0.04f) * count;
        player.heal(healAmount);

        // 冷却 20 秒
        float reduction = getCooldownReduction(player);
        int actualCooldown = (int) (400 * (1.0f - reduction));
        player.getCooldowns().addCooldown(Moditems.Mortal_Reminder.get(), actualCooldown);
    }

    private void onMortalReminderHit(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        var source = event.getSource();
        if (!(source.getEntity() instanceof Player player)) return;
        if (source.getEntity() == event.getEntity()) return;
        if (!(event.getEntity() instanceof net.minecraft.world.entity.LivingEntity target)) return;

        int count = countCharmItems(player, Moditems.Mortal_Reminder.get());
        if (count == 0) return;

        // 施加"重伤"效果，持续 3 秒
        target.addEffect(new MobEffectInstance(ModEffects.GRIEVOUS_WOUNDS, 60, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));
    }

    private void onPureSkyHit(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        var source = event.getSource();
        if (!(source.getEntity() instanceof Player player)) return;
        if (source.getEntity() == event.getEntity()) return;
        if (!(event.getEntity() instanceof net.minecraft.world.entity.LivingEntity target)) return;

        int count = countCharmItems(player, Moditems.Pure_Sky.get());
        if (count == 0) return;

        // 被动冷却用 persistentData，8 秒 = 160 tick
        long currentTime = player.level().getGameTime();
        long lastTrigger = player.getPersistentData().getLong("pure_sky_passive_cooldown");
        long cooldownTicks = (long) (160 * (1.0f - getCooldownReduction(player)));
        if (currentTime - lastTrigger < cooldownTicks) return;

        // 记录触发时间
        player.getPersistentData().putLong("pure_sky_passive_cooldown", currentTime);

        // 施加缓慢 I 持续 3 秒
        target.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 60, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));

        // 施加"残废"标记，持续 3 秒
        target.addEffect(new MobEffectInstance(ModEffects.MALFUNCTION, 60, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));
    }

    private void onMalfunctionAttack(net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent event) {
        // 检查攻击者是否有"残废"标记
        if (!(event.getSource().getEntity() instanceof net.minecraft.world.entity.LivingEntity attacker)) return;
        if (!attacker.hasEffect(ModEffects.MALFUNCTION)) return;

        // 攻击者残废 → 造成的伤害降低 20%（对任何人）
        event.setAmount(event.getAmount() * 0.8f);
    }

    private void onDoomsdayHit(net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent event) {
        var source = event.getSource();
        if (!(source.getEntity() instanceof Player player)) return;
        if (source.getEntity() == event.getEntity()) return;
        if (!(event.getEntity() instanceof net.minecraft.world.entity.LivingEntity target)) return;
        if (target.isDeadOrDying()) return;

        int count = countCharmItems(player, Moditems.Doomsday.get());
        if (count == 0) return;

        // 1 秒独立冷却（用 persistentData，不占用 getCooldowns）
        long currentTime = player.level().getGameTime();
        long lastHit = player.getPersistentData().getLong("doomsday_ruin_cooldown");
        if (currentTime - lastHit < 20) return;
        player.getPersistentData().putLong("doomsday_ruin_cooldown", currentTime);

        // 额外伤害：16 + 7% 目标当前生命值（直接加到本次伤害上）
        float bonusDamage = 16.0f + target.getHealth() * 0.07f;
        event.setAmount(event.getAmount() + bonusDamage);
    }

    private void onBloodweeperTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return;
        if (player.tickCount % 20 != 0) return; // 每秒检查一次

        int count = countCharmItems(player, Moditems.Bloodweeper.get());
        if (count == 0) return;

        // 1. 必须满血
        if (player.getHealth() < player.getMaxHealth()) return;

        // 2. 检查冷却
        if (player.getCooldowns().isOnCooldown(Moditems.Bloodweeper.get())) return;

        // 3. 计算需要的吸收等级
        float absorptionNeeded = player.getMaxHealth() * 0.5f;
        int amplifier = (int) Math.ceil(absorptionNeeded / 4.0) - 1;
        if (amplifier < 0) amplifier = 0;

        // 4. 挂吸收效果，持续 30 秒
        player.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 600, amplifier, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));

        // 5. 冷却 30 秒（吃冷却缩减）
        float reduction = getCooldownReduction(player);
        int actualCooldown = (int) (600 * (1.0f - reduction));
        player.getCooldowns().addCooldown(Moditems.Bloodweeper.get(), actualCooldown);
    }

    public static float getCritChance(Player player) {
        int gloves = countCharmItems(player, Moditems.Boxing_Gloves.get());
        int brand = countCharmItems(player, Moditems.Thunderclap_Brand.get());
        int piercer = countCharmItems(player, Moditems.Cloud_Piercer.get());
        int eternity = countCharmItems(player, Moditems.Eternity_Blade.get());
        int masterSword = countCharmItems(player, Moditems.Master_Sword.get());
        int shadowBlade = countCharmItems(player, Moditems.Shadow_Blade.get());
        int sunchaser = countCharmItems(player, Moditems.Sunchaser.get());
        int daybreaker = countCharmItems(player, Moditems.Daybreaker_Of_Virtue.get());
        int sleeve = countCharmItems(player, Moditems.Shadow_Sleeve_Arrow.get());
        int steadfast = countCharmItems(player, Moditems.Steadfast_Heart.get());
        int handOfJustice = countCharmItems(player, Moditems.Hand_Of_Justice.get());
        int radiantSteadfast = countCharmItems(player, Moditems.Radiant_Steadfast_Heart.get());
        int radiantHandOfJustice = countCharmItems(player, Moditems.Radiant_Hand_Of_Justice.get());
        float chance = gloves * 0.08f + brand * 0.12f + piercer * 0.12f + eternity * 0.20f + masterSword * 0.20f + shadowBlade * 0.20f + sunchaser * 0.15f + daybreaker * 0.15f + sleeve * 0.20f
                + steadfast * 0.20f + handOfJustice * 0.20f + radiantSteadfast * 0.40f + radiantHandOfJustice * 0.40f;

        // 智剑连心：暴击率 +20%（直接加 0.20 个绝对值，不是乘算）
        if (player.hasEffect(ModEffects.SOULSTEEL_SYNC)) {
            chance += 0.20f;
        }

        // 转魄：暴击率 +50%（同样是绝对值）
        if (player.hasEffect(ModEffects.SPECTRAL_TRANSMIGRATION)) {
            chance += 0.50f;
        }

        // 倾诉之肉身：暴击率 +20%（绝对值）
        if (player.hasEffect(ModEffects.SORROWING_BODY)) {
            chance += 0.20f;
        }

        // 升格：每层 +2.5%（每件独立计数，多件累加）
        var ascensionCurios = CuriosApi.getCuriosInventory(player);
        if (ascensionCurios.isPresent()) {
            var ascensionHandler = ascensionCurios.get().getStacksHandler("charm");
            if (ascensionHandler.isPresent()) {
                var ascensionStacks = ascensionHandler.get().getStacks();
                for (int i = 0; i < ascensionStacks.getSlots(); i++) {
                    var ascensionStack = ascensionStacks.getStackInSlot(i);
                    if (!ascensionStack.is(Moditems.Sublime_Object.get())) continue;

                    int asc = ascensionStack.getOrDefault(ModDataComponents.ASCENSION_STACKS.get(), 0);
                    chance += asc * 0.025f;
                }
            }
        }

        // Hearts: Demiurge +50% / Creation +72% of current crit rate / Ruin(transformed) +16%
        if (countCharmItems(player, Moditems.Hearts_Gather_As_One.get()) > 0) {
            if (hasDemiurge(player)) {
                chance += 0.50f;
            }

            int heartsFlagsNow = heartsFlags(player);

            if ((heartsFlagsNow & (1 << 0)) != 0) {
                chance += chance * 0.72f;
            }
            if (player.hasEffect(ModEffects.ETERNAL_BURNING)) {
                chance += 0.16f;
            }
        }

        // 因果尽偿：无量忿怒 +20% 暴击率
        if (player.hasEffect(ModEffects.INFINITE_FURY)) {
            chance += 0.20f;
        }

        // 与祂共演：欢愉万相 +12% 暴击率
        if (player.hasEffect(ModEffects.FACES_OF_ELATION)) {
            chance += 0.12f;
        }

        // 有我在：每点隐藏分 +0.40% 暴击率
        int carryMmr = bumpItemInt(player, Moditems.Carry_Win.get(),
                ModDataComponents.HIDDEN_MMR.get(), 0, 300);
        if (carryMmr > 0) {
            chance += carryMmr * 0.004f;
        }

        return chance;
    }

    /**
     * 收集半径内的所有"友方"：所有玩家 + 自己驯服的生物（狼/猫/鹦鹉/马/驴/骡/羊驼…）
     * 判定依据：OwnableEntity#getOwner() == 该玩家
     */
    /** 判断某个生物是否算作 owner 的"队友"（含自己的宠物与队友的宠物） */
    public static boolean isAllyAttacker(Player owner,
                                         net.minecraft.world.entity.LivingEntity attacker) {
        if (attacker == owner) return true;

        if (attacker instanceof Player p) {
            return getAllies(owner, 64.0).contains(p);
        }

        if (attacker instanceof net.minecraft.world.entity.OwnableEntity ownable) {
            var petOwner = ownable.getOwner();
            if (petOwner == owner) return true;
            if (petOwner instanceof Player p) {
                return p == owner || getAllies(owner, 64.0).contains(p);
            }
        }
        return false;
    }
    public static java.util.List<net.minecraft.world.entity.LivingEntity> getAllies(Player player, double radius) {
        java.util.List<net.minecraft.world.entity.LivingEntity> result = new java.util.ArrayList<>();

        var candidates = player.level().getEntitiesOfClass(
                net.minecraft.world.entity.LivingEntity.class,
                player.getBoundingBox().inflate(radius)
        );

        for (var entity : candidates) {
            if (entity instanceof Player) {
                result.add(entity);
            } else if (entity instanceof net.minecraft.world.entity.OwnableEntity ownable
                    && ownable.getOwner() == player) {
                result.add(entity);
            }
        }
        return result;
    }

    /** 恢复饥饿值与等量饱和度（两者都不会超过上限） */
    private static void restoreFood(Player player, int amount) {
        if (amount <= 0) return;

        // 叙述性诡计：每次获得饥饿值/饱和度都额外 +2
        if (countCharmItems(player, Moditems.Red_Herring.get()) > 0) {
            amount += 2;
        }

        var food = player.getFoodData();
        food.setFoodLevel(Math.min(food.getFoodLevel() + amount, 20));
        food.setSaturation(Math.min(food.getSaturationLevel() + amount, 20.0F));

        accumulateMemHunger(player, amount);
    }

    /**
     * 造成"通过护甲计算"的伤害。
     * 用 mob_attack 伤害类型（不在 bypasses_armor 里），且不绑定攻击者，
     * 因此不会触发"玩家攻击时"类被动（呼剑如影、亢心、烬煨、转魄等）。
     */
    /** 技能伤害深度：>0 表示当前是我方技能造成的伤害，应跳过"攻击触发"类监听，避免递归 */
    private static int skillDamageDepth = 0;

    public static boolean isSkillDamage() {
        return skillDamageDepth > 0;
    }
    public static void hurtThroughArmor(net.minecraft.world.entity.LivingEntity target, float amount) {
        if (amount <= 0) return;
        target.invulnerableTime = 0;
        target.hurt(target.damageSources().source(net.minecraft.world.damagesource.DamageTypes.MOB_ATTACK), amount);
        // 结算后清空无敌帧：否则这 10 tick 内玩家的正常攻击会被吞掉
        target.invulnerableTime = 0;
    }

    /** 过护甲的伤害，并忽略目标 armorPen 比例的护甲值（0.2 = 无视 20% 护甲） */
    public static void hurtThroughArmorWithPen(net.minecraft.world.entity.LivingEntity target,
                                               float amount, float armorPen) {
        if (amount <= 0) return;

        float armor = (float) target.getAttributeValue(
                net.minecraft.world.entity.ai.attributes.Attributes.ARMOR) * (1.0f - armorPen);
        float toughness = (float) target.getAttributeValue(
                net.minecraft.world.entity.ai.attributes.Attributes.ARMOR_TOUGHNESS);

        var source = target.damageSources().source(net.minecraft.world.damagesource.DamageTypes.MOB_ATTACK);
        float afterArmor = net.minecraft.world.damagesource.CombatRules.getDamageAfterAbsorb(
                target, amount, source, armor, toughness);

        // 护甲已经手动算过一次，这里用 magic 结算，避免再被扣一次
        target.invulnerableTime = 0;
        target.hurt(target.damageSources().magic(), Math.max(afterArmor, 0.0F));
        target.invulnerableTime = 0;
    }

    /** 过护甲伤害，并把击杀记给 credit（技能伤害：吃增伤/穿透，不产生击退） */
    public static void hurtThroughArmor(net.minecraft.world.entity.LivingEntity target,
                                        float amount, Player credit) {
        if (amount <= 0.0f) return;

        if (credit == null) {
            hurtThroughArmor(target, amount);
            return;
        }

        if (!(target instanceof Player)) {
            target.setLastHurtByPlayer(credit);
        }

        skillDamageDepth++;
        try {
            target.invulnerableTime = 0;
            var velocity = target.getDeltaMovement();
            target.hurt(target.damageSources().playerAttack(credit), amount);
            target.setDeltaMovement(velocity);   // 技能伤害不产生击退
            target.hurtMarked = true;
        } finally {
            target.invulnerableTime = 0;
            skillDamageDepth--;
        }
    }

    /** 无视部分护甲，并把击杀记给 credit（技能伤害：吃增伤，不产生击退） */
    public static void hurtThroughArmorWithPen(net.minecraft.world.entity.LivingEntity target,
                                               float amount, float armorPen, Player credit) {
        if (amount <= 0.0f) return;

        if (credit == null) {
            hurtThroughArmorWithPen(target, amount, armorPen);
            return;
        }

        if (!(target instanceof Player)) {
            target.setLastHurtByPlayer(credit);
        }

        skillDamageDepth++;
        try {
            target.invulnerableTime = 0;
            var velocity = target.getDeltaMovement();
            target.hurt(target.damageSources().playerAttack(credit), amount);
            target.setDeltaMovement(velocity);   // 技能伤害不产生击退
            target.hurtMarked = true;
        } finally {
            target.invulnerableTime = 0;
            skillDamageDepth--;
        }

        // 云火赐：受到"无视护甲"的伤害 → 额外吃攻击者 100% 攻击力
        if (target.hasEffect(ModEffects.CLOUDFLAME_LUSTER)) {
            float extra = (float) credit.getAttributeValue(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE);
            if (extra > 0.0f) {
                hurtThroughArmor(target, extra, credit);
            }
        }
    }

    /** 过护甲的伤害，并直接扣掉目标的 ignoreArmorPoints 点护甲值（12 = 无视 12 点护甲） */
    public static void hurtThroughArmorIgnoreFlat(net.minecraft.world.entity.LivingEntity target,
                                                  float amount, float ignoreArmorPoints) {
        if (amount <= 0) return;

        float armor = Math.max(0.0f, (float) target.getAttributeValue(
                net.minecraft.world.entity.ai.attributes.Attributes.ARMOR) - ignoreArmorPoints);
        float toughness = (float) target.getAttributeValue(
                net.minecraft.world.entity.ai.attributes.Attributes.ARMOR_TOUGHNESS);

        var source = target.damageSources().source(
                net.minecraft.world.damagesource.DamageTypes.MOB_ATTACK);
        float afterArmor = net.minecraft.world.damagesource.CombatRules.getDamageAfterAbsorb(
                target, amount, source, armor, toughness);

        target.invulnerableTime = 0;
        target.hurt(target.damageSources().magic(), Math.max(afterArmor, 0.0F));
        target.invulnerableTime = 0;
    }

    /** 同上，并把击杀记给 credit */
    public static void hurtThroughArmorIgnoreFlat(net.minecraft.world.entity.LivingEntity target,
                                                  float amount, float ignoreArmorPoints, Player credit) {
        if (credit != null && !(target instanceof Player)) {
            target.setLastHurtByPlayer(credit);
        }
        hurtThroughArmorIgnoreFlat(target, amount, ignoreArmorPoints);
    }

    /** 是否是被驯服的生物（有任何主人） */
    public static boolean isTamed(net.minecraft.world.entity.LivingEntity entity) {
        return entity instanceof net.minecraft.world.entity.OwnableEntity ownable && ownable.getOwner() != null;
    }

    /**
     * 范围伤害的目标筛选：
     * 自己不打；玩家看 chimeraFriendlyFire 规则；任何有主的生物一律不打（含队友宠物）
     * @return true = 这个目标应该吃到范围伤害
     */
    public static boolean isAoeTargetValid(Player caster, net.minecraft.world.entity.LivingEntity target) {
        if (target == caster) return false;
        if (target instanceof Player) return isFriendlyFireEnabled(caster.level());
        if (isTamed(target)) return false;
        return true;
    }

    /**
     * 反解：要让 getDamageAfterAbsorb 用给定护甲算完后正好等于 targetAfterArmor，
     * 需要传入多少原始伤害。
     */
    public static float solveOriginalDamage(
            net.minecraft.world.entity.LivingEntity target,
            net.minecraft.world.damagesource.DamageSource source,
            float targetAfterArmor,
            float armor,
            float toughness) {

        if (targetAfterArmor <= 0) return 0;

        float lo = 0.0f;
        float hi = Math.max(targetAfterArmor * 20.0f, 100.0f);

        // 确保上界够大
        float hiResult = net.minecraft.world.damagesource.CombatRules.getDamageAfterAbsorb(
                target, hi, source, armor, toughness);
        if (hiResult < targetAfterArmor) {
            return hi;
        }

        for (int i = 0; i < 30; i++) {
            float mid = (lo + hi) * 0.5f;
            float r = net.minecraft.world.damagesource.CombatRules.getDamageAfterAbsorb(
                    target, mid, source, armor, toughness);
            if (r < targetAfterArmor) {
                lo = mid;
            } else {
                hi = mid;
            }
        }
        return (lo + hi) * 0.5f;
    }

    private void onMasterSwordHit(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        var source = event.getSource();
        if (!(source.getEntity() instanceof Player player)) return;
        if (source.getEntity() == event.getEntity()) return;

        int count = countCharmItems(player, Moditems.Master_Sword.get());
        if (count == 0) return;

        long currentTime = player.level().getGameTime();

        // 读取当前 buff 状态
        long buffEnd = player.getPersistentData().getLong("master_sword_buff_end");
        int strengthLevel = player.getPersistentData().getInt("master_sword_strength_level");

        if (currentTime < buffEnd) {
            // buff 期间，力量等级 +1（上限 30）
            strengthLevel = Math.min(strengthLevel + 1, 30);
        } else {
            // buff 过期，重新开始
            strengthLevel = 1;
        }

        // 记录新的 buff 结束时间（3 秒 = 60 tick）
        player.getPersistentData().putLong("master_sword_buff_end", currentTime + 60);
        player.getPersistentData().putInt("master_sword_strength_level", strengthLevel);

        // 速度 II 持续 3 秒（amplifier = 1）
        player.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 60, 1, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));
        // 力量 N 持续 3 秒（amplifier = N - 1）
        player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 60, strengthLevel - 1, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));
    }

    private void onSparkforgedDaggerHit(net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent event) {
        var source = event.getSource();
        if (!(source.getEntity() instanceof Player player)) return;
        if (source.getEntity() == event.getEntity()) return;
        if (!(event.getEntity() instanceof net.minecraft.world.entity.LivingEntity target)) return;
        if (target.isDeadOrDying()) return;

        int count = countCharmItems(player, Moditems.Sparkforged_Dagger.get());
        if (count == 0) return;

        // 1. 电弧：直接在即将发生的伤害上加 8 点
        event.setAmount(event.getAmount() + 8.0f);

        // 2. 攻击计数器 +1
        int attackCount = player.getPersistentData().getInt("sparkforged_attack_count") + 1;
        player.getPersistentData().putInt("sparkforged_attack_count", attackCount);

        // 3. 每 3 次攻击触发闪电
        if (attackCount >= 3) {
            long currentTime = player.level().getGameTime();
            long lastLightning = player.getPersistentData().getLong("sparkforged_lightning_cooldown");

            // 1 秒冷却
            if (currentTime - lastLightning >= 20) {
                player.getPersistentData().putLong("sparkforged_lightning_cooldown", currentTime);
                player.getPersistentData().putInt("sparkforged_attack_count", 0);

                // 闪电额外造成 28 点伤害
                event.setAmount(event.getAmount() + 28.0f);

                if (target.level() instanceof ServerLevel serverLevel) {
                    var bolt = net.minecraft.world.entity.EntityType.LIGHTNING_BOLT.create(serverLevel);
                    if (bolt != null) {
                        bolt.moveTo(target.position());
                        bolt.setVisualOnly(true);
                        serverLevel.addFreshEntity(bolt);
                    }
                }
            }
        }
    }

    private void onShadowBladeHit(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        var source = event.getSource();
        if (!(source.getEntity() instanceof Player player)) return;
        if (source.getEntity() == event.getEntity()) return;

        int count = countCharmItems(player, Moditems.Shadow_Blade.get());
        if (count == 0) return;

        // 记录 buff 结束时间到 3 秒（60 tick）
        long currentTime = player.level().getGameTime();
        player.getPersistentData().putLong("shadow_blade_buff_end", currentTime + 60);

        // 攻速 +20%
        var atkSpeedAttr = player.getAttribute(net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_SPEED);
        if (atkSpeedAttr != null) {
            net.minecraft.resources.ResourceLocation id = net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(MOD_ID, "shadow_blade_storm_attack_speed");
            atkSpeedAttr.removeModifier(id);
            atkSpeedAttr.addTransientModifier(new AttributeModifier(id, 0.20, AttributeModifier.Operation.ADD_MULTIPLIED_BASE));
        }

        // 移速 +10%
        var moveSpeedAttr = player.getAttribute(net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED);
        if (moveSpeedAttr != null) {
            net.minecraft.resources.ResourceLocation id = net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(MOD_ID, "shadow_blade_storm_move_speed");
            moveSpeedAttr.removeModifier(id);
            moveSpeedAttr.addTransientModifier(new AttributeModifier(id, 0.10, AttributeModifier.Operation.ADD_MULTIPLIED_BASE));
        }
    }

    private void onShadowBladeTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return;

        long currentTime = player.level().getGameTime();
        long buffEnd = player.getPersistentData().getLong("shadow_blade_buff_end");

        // buff 未过期 → 什么都不做
        if (currentTime < buffEnd) return;

        // buff 已过期 → 移除修饰符
        var atkSpeedAttr = player.getAttribute(net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_SPEED);
        if (atkSpeedAttr != null) {
            atkSpeedAttr.removeModifier(net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(MOD_ID, "shadow_blade_storm_attack_speed"));
        }

        var moveSpeedAttr = player.getAttribute(net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED);
        if (moveSpeedAttr != null) {
            moveSpeedAttr.removeModifier(net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(MOD_ID, "shadow_blade_storm_move_speed"));
        }
    }

    private void onAxeOfTormentHit(net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent event) {
        if (event.getSource().is(net.minecraft.tags.DamageTypeTags.BYPASSES_ARMOR)) return;   // 真实伤害不需要穿透补偿
        if (!(event.getSource().getEntity() instanceof Player player)) return;
        if (!(event.getEntity() instanceof net.minecraft.world.entity.LivingEntity target)) return;

        int count = countCharmItems(player, Moditems.Axe_Of_Torment.get());
        if (count == 0) return;

        double armor = target.getAttributeValue(net.minecraft.world.entity.ai.attributes.Attributes.ARMOR);
        if (armor <= 0) return;

        double toughness = target.getAttributeValue(net.minecraft.world.entity.ai.attributes.Attributes.ARMOR_TOUGHNESS);
        float originalDamage = event.getAmount();

        // 无视 13.5 点护甲后，希望的最终伤害
        float newArmor = (float) Math.max(0, armor - 13.5);
        float targetAfter = net.minecraft.world.damagesource.CombatRules.getDamageAfterAbsorb(
                target, originalDamage, event.getSource(), newArmor, (float) toughness);

        float solved = solveOriginalDamage(target, event.getSource(), targetAfter, (float) armor, (float) toughness);
        event.setAmount(solved);
    }

    private void onFellTheMightyHit(net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent event) {
        if (!(event.getSource().getEntity() instanceof Player player)) return;
        if (!(event.getEntity() instanceof net.minecraft.world.entity.LivingEntity target)) return;

        int count = countCharmItems(player, Moditems.Fell_The_Mighty.get());
        if (count == 0) return;

        // 目标当前生命值低于最大生命值的 50%
        if (target.getHealth() >= target.getMaxHealth() * 0.5f) return;

        // 额外 30% 伤害
        event.setAmount(event.getAmount() * 1.3f);
    }

    private void onSunchaserTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return;

        long currentTime = player.level().getGameTime();
        long buffEnd = player.getPersistentData().getLong("sunchaser_buff_end");

        // buff 未过期 → 什么都不做
        if (currentTime < buffEnd) return;

        // buff 已过期 → 移除修饰符
        var rangeAttr = player.getAttribute(net.minecraft.world.entity.ai.attributes.Attributes.ENTITY_INTERACTION_RANGE);
        if (rangeAttr != null) {
            rangeAttr.removeModifier(net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(MOD_ID, "sunchaser_chase_range"));
        }

        var speedAttr = player.getAttribute(net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED);
        if (speedAttr != null) {
            speedAttr.removeModifier(net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(MOD_ID, "sunchaser_chase_speed"));
        }
    }

    private void onWindchaserHit(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        var source = event.getSource();
        if (!(source.getEntity() instanceof Player player)) return;
        if (source.getEntity() == event.getEntity()) return;

        int count = countCharmItems(player, Moditems.Windchaser.get());
        if (count == 0) return;

        long currentTime = player.level().getGameTime();
        long buffEnd = player.getPersistentData().getLong("windchaser_buff_end");
        int stacks = player.getPersistentData().getInt("windchaser_stacks");

        if (currentTime < buffEnd) {
            stacks = Math.min(stacks + 1, 5);
        } else {
            stacks = 1;
        }

        player.getPersistentData().putLong("windchaser_buff_end", currentTime + 60); // 3 秒 = 60 tick
        player.getPersistentData().putInt("windchaser_stacks", stacks);

        // 更新攻速 + 移速修饰符
        updateWindchaserModifiers(player, stacks);
    }

    private void onWindchaserTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return;

        long currentTime = player.level().getGameTime();
        long buffEnd = player.getPersistentData().getLong("windchaser_buff_end");
        if (currentTime < buffEnd) return;

        // buff 过期，清除修饰符与层数
        updateWindchaserModifiers(player, 0);
        player.getPersistentData().putInt("windchaser_stacks", 0);
    }

    private void onWindchaserDamage(net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent event) {
        if (!(event.getSource().getEntity() instanceof Player player)) return;

        int count = countCharmItems(player, Moditems.Windchaser.get());
        if (count == 0) return;

        long currentTime = player.level().getGameTime();
        long buffEnd = player.getPersistentData().getLong("windchaser_buff_end");
        if (currentTime >= buffEnd) return;

        int stacks = player.getPersistentData().getInt("windchaser_stacks");
        if (stacks <= 0) return;

        // 每层 +2% 伤害
        float multiplier = 1.0f + stacks * 0.02f;
        event.setAmount(event.getAmount() * multiplier);
    }

    private void updateWindchaserModifiers(Player player, int stacks) {
        var attackSpeedAttr = player.getAttribute(net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_SPEED);
        if (attackSpeedAttr != null) {
            net.minecraft.resources.ResourceLocation id = net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(MOD_ID, "windchaser_dynamic_attack_speed");
            attackSpeedAttr.removeModifier(id);
            if (stacks > 0) {
                attackSpeedAttr.addTransientModifier(new AttributeModifier(id, stacks * 0.02, AttributeModifier.Operation.ADD_MULTIPLIED_BASE));
            }
        }

        var moveSpeedAttr = player.getAttribute(net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED);
        if (moveSpeedAttr != null) {
            net.minecraft.resources.ResourceLocation id = net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(MOD_ID, "windchaser_dynamic_move_speed");
            moveSpeedAttr.removeModifier(id);
            if (stacks > 0) {
                moveSpeedAttr.addTransientModifier(new AttributeModifier(id, stacks * 0.02, AttributeModifier.Operation.ADD_MULTIPLIED_BASE));
            }
        }
    }

    private void onShadowSleeveArrowTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return;

        long currentTime = player.level().getGameTime();
        long buffEnd = player.getPersistentData().getLong("shadow_sleeve_arrow_buff_end");

        // buff 未过期 → 每秒恢复生命 + 刷新移速修饰符
        if (currentTime < buffEnd) {
            // 每秒恢复一次
            if (player.tickCount % 20 == 0) {
                float healAmount = 13.0f + player.getMaxHealth() * 0.06f;
                player.heal(healAmount);
            }
            return;
        }

        // buff 已过期 → 移除移速修饰符
        var speedAttr = player.getAttribute(net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED);
        if (speedAttr != null) {
            speedAttr.removeModifier(net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(MOD_ID, "shadow_sleeve_arrow_traceless_speed"));
        }
    }

    private void onSplendorTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return;

        long currentTime = player.level().getGameTime();
        long buffEnd = player.getPersistentData().getLong("splendor_moon_guard_end");

        // buff 未过期 → 什么都不做
        if (currentTime < buffEnd) return;

        // buff 已过期 → 移除移速归零修饰符
        var speedAttr = player.getAttribute(net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED);
        if (speedAttr != null) {
            speedAttr.removeModifier(net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(MOD_ID, "splendor_moon_guard_immobile"));
        }
    }

    private void onSplendorAttack(net.neoforged.neoforge.event.entity.player.AttackEntityEvent event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return;

        long currentTime = player.level().getGameTime();
        long buffEnd = player.getPersistentData().getLong("splendor_moon_guard_end");
        if (currentTime < buffEnd) {
            event.setCanceled(true);
        }
    }

    private void onSplendorEffect(net.neoforged.neoforge.event.entity.living.MobEffectEvent.Applicable event) {
        if (!(event.getEntity() instanceof Player player)) return;

        long currentTime = player.level().getGameTime();
        long buffEnd = player.getPersistentData().getLong("splendor_moon_guard_end");
        if (currentTime >= buffEnd) return;

        // 只免疫负面效果（HARMFUL）
        if (event.getEffectInstance().getEffect().value().getCategory() == net.minecraft.world.effect.MobEffectCategory.HARMFUL) {
            event.setResult(net.neoforged.neoforge.event.entity.living.MobEffectEvent.Applicable.Result.DO_NOT_APPLY);
        }
    }

    private void onBlazingDominatorTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return;
        if (player.tickCount % 5 != 0) return; // 每 0.25 秒检查一次

        int count = countCharmItems(player, Moditems.Blazing_Dominator.get());
        if (count == 0) return;

        long currentTime = player.level().getGameTime();

        // 检查 buff 是否已过期，如果过期就移除移速修饰符
        long buffEnd = player.getPersistentData().getLong("blazing_dominator_buff_end");
        if (currentTime >= buffEnd && buffEnd > 0) {
            var speedAttr = player.getAttribute(net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED);
            if (speedAttr != null) {
                speedAttr.removeModifier(net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(MOD_ID, "blazing_dominator_shield_speed"));
            }
            player.getPersistentData().putLong("blazing_dominator_buff_end", 0);
        }

        // 检查血量是否低于 30%
        if (player.getHealth() >= player.getMaxHealth() * 0.3f) return;

        // 检查冷却
        if (player.getCooldowns().isOnCooldown(Moditems.Blazing_Dominator.get())) return;

        // 触发护盾
        triggerBlazingShield(player);
    }

    private void triggerBlazingShield(Player player) {
        long currentTime = player.level().getGameTime();

        // 1. 清除身上所有负面效果
        var activeEffects = new java.util.ArrayList<>(player.getActiveEffects());
        for (var effect : activeEffects) {
            if (effect.getEffect().value().getCategory() == net.minecraft.world.effect.MobEffectCategory.HARMFUL) {
                player.removeEffect(effect.getEffect());
            }
        }

        // 2. 挂伤害吸收，持续 4 秒
        float absorptionAmount = 50.0f + player.getMaxHealth() * 0.075f;
        int amplifier = (int) Math.ceil(absorptionAmount / 4.0) - 1;
        if (amplifier < 0) amplifier = 0;
        player.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 80, amplifier, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));

        // 3. 移速 +30%，持续 4 秒
        var speedAttr = player.getAttribute(net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED);
        if (speedAttr != null) {
            net.minecraft.resources.ResourceLocation id = net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(MOD_ID, "blazing_dominator_shield_speed");
            speedAttr.removeModifier(id);
            speedAttr.addTransientModifier(new AttributeModifier(id, 0.30, AttributeModifier.Operation.ADD_MULTIPLIED_BASE));
        }

        // 4. 记录 buff 结束时间
        player.getPersistentData().putLong("blazing_dominator_buff_end", currentTime + 80);

        // 5. 冷却 90 秒（吃冷却缩减）
        float reduction = getCooldownReduction(player);
        int actualCooldown = (int) (1800 * (1.0f - reduction));
        player.getCooldowns().addCooldown(Moditems.Blazing_Dominator.get(), actualCooldown);
    }

    private void onBlazingDominatorClearEffect(net.neoforged.neoforge.event.entity.living.MobEffectEvent.Applicable event) {
        // 占位方法，将来如果需要在这里拦截什么效果可以加
    }

    private void onTwilightStreamHit(net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent event) {
        if (event.getSource().is(net.minecraft.tags.DamageTypeTags.BYPASSES_ARMOR)) return;   // 真实伤害不需要穿透补偿
        var source = event.getSource();
        if (!(source.getEntity() instanceof Player player)) return;
        if (source.getEntity() == event.getEntity()) return;
        if (!(event.getEntity() instanceof net.minecraft.world.entity.LivingEntity target)) return;

        int count = countCharmItems(player, Moditems.Twilight_Stream.get());
        if (count == 0) return;

        // 更新层数（最多 6 层，持续 4 秒）
        MobEffectInstance existing = target.getEffect(ModEffects.PURIFICATION);
        int currentLayers = existing == null ? 0 : existing.getAmplifier() + 1;
        int newLayers = Math.min(currentLayers + 1, 6);
        target.addEffect(new MobEffectInstance(
                ModEffects.PURIFICATION,
                80,
                newLayers - 1,
                false,
                false
        ));

        double armor = target.getAttributeValue(net.minecraft.world.entity.ai.attributes.Attributes.ARMOR);
        if (armor <= 0) return;
        double toughness = target.getAttributeValue(net.minecraft.world.entity.ai.attributes.Attributes.ARMOR_TOUGHNESS);
        float originalDamage = event.getAmount();

        float newArmor = (float) Math.max(0, armor - newLayers * 4.0);
        float targetAfter = net.minecraft.world.damagesource.CombatRules.getDamageAfterAbsorb(
                target, originalDamage, event.getSource(), newArmor, (float) toughness);

        float solved = solveOriginalDamage(target, event.getSource(), targetAfter, (float) armor, (float) toughness);
        event.setAmount(solved);
    }

    private void onGoldenBladeHit(net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent event) {
        var source = event.getSource();
        if (!(source.getEntity() instanceof Player player)) return;
        if (source.getEntity() == event.getEntity()) return;
        if (!(event.getEntity() instanceof net.minecraft.world.entity.LivingEntity target)) return;

        int count = countCharmItems(player, Moditems.Golden_Blade.get());
        if (count == 0) return;

        long currentTime = player.level().getGameTime();
        long buffEnd = player.getPersistentData().getLong("golden_blade_buff_end");
        int stacks = player.getPersistentData().getInt("golden_blade_stacks");

        // 1. buff 过期就重置层数
        if (currentTime >= buffEnd) {
            stacks = 0;
        }

        // 2. 已经是满层（2 层）→ 本次攻击额外造成 30% 攻击力伤害
        if (stacks >= 2) {
            long lastBonus = player.getPersistentData().getLong("golden_blade_bonus_cooldown");
            if (currentTime - lastBonus >= 20) {   // 1 秒 = 20 tick
                player.getPersistentData().putLong("golden_blade_bonus_cooldown", currentTime);

                float bonusDamage = (float) (player.getAttributeValue(
                        net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE) * 0.30);
                event.setAmount(event.getAmount() + bonusDamage);
            }
        }

        // 3. 叠层（最多 2 层），刷新 buff 时间（5 秒 = 100 tick）
        stacks = Math.min(stacks + 1, 2);
        player.getPersistentData().putInt("golden_blade_stacks", stacks);
        player.getPersistentData().putLong("golden_blade_buff_end", currentTime + 100);

        // 4. 更新攻速修饰符
        updateGoldenBladeModifiers(player, stacks);
    }

    private void onGoldenBladeTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return;

        long currentTime = player.level().getGameTime();
        long buffEnd = player.getPersistentData().getLong("golden_blade_buff_end");

        // buff 未过期 → 什么都不做
        if (currentTime < buffEnd) return;

        // 已过期 → 清零层数、移除修饰符
        int stacks = player.getPersistentData().getInt("golden_blade_stacks");
        if (stacks == 0) return;

        player.getPersistentData().putInt("golden_blade_stacks", 0);
        updateGoldenBladeModifiers(player, 0);
    }

    private void updateGoldenBladeModifiers(Player player, int stacks) {
        var attackSpeedAttr = player.getAttribute(net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_SPEED);
        if (attackSpeedAttr != null) {
            net.minecraft.resources.ResourceLocation id =
                    net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(MOD_ID, "golden_blade_holy_sword_attack_speed");
            attackSpeedAttr.removeModifier(id);
            if (stacks > 0) {
                attackSpeedAttr.addTransientModifier(new AttributeModifier(
                        id,
                        stacks * 0.10,
                        AttributeModifier.Operation.ADD_MULTIPLIED_BASE
                ));
            }
        }
    }

    private void onNightmaresFangHit(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        var source = event.getSource();
        if (!(source.getEntity() instanceof Player player)) return;
        if (source.getEntity() == event.getEntity()) return;
        if (!(event.getEntity() instanceof net.minecraft.world.entity.LivingEntity target)) return;

        int count = countCharmItems(player, Moditems.Nightmares_Fang.get());
        if (count == 0) return;

        // 施加"重伤"效果，持续 3 秒（60 tick）
        target.addEffect(new MobEffectInstance(ModEffects.GRIEVOUS_WOUNDS, 60, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));
    }

    private void onHolyGrailTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return;

        int count = countCharmItems(player, Moditems.Holy_Grail.get());
        if (count == 0) return;

        // 每秒（20 tick）触发一次
        if (player.tickCount == 0 || player.tickCount % 20 != 0) return;

        var foodData = player.getFoodData();
        boolean wasFull = foodData.getFoodLevel() >= 20;

        // 1. 回复 1.5% 饱食度（= 0.3 点/tick × count），用累加器处理小数
        float foodAccum = player.getPersistentData().getFloat("holy_grail_food_accum");
        foodAccum += 0.3f * count;

        if (foodAccum >= 1.0f) {
            int toAdd = (int) foodAccum;
            foodAccum -= toAdd;
            restoreFood(player, toAdd);
        }
        player.getPersistentData().putFloat("holy_grail_food_accum", foodAccum);

        // 2. 根据饱食度是否已满，回复生命值
        //    - 已满：1% 最大生命值 / 秒
        //    - 未满：0.5% 最大生命值 / 秒
        float maxHealth = player.getMaxHealth();
        float healAmount = wasFull
                ? maxHealth * 0.01f * count
                : maxHealth * 0.005f * count;

        if (healAmount > 0) {
            player.heal(healAmount);
        }
    }

    private void onScepterOfReverberationHit(net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent event) {
        var source = event.getSource();
        if (!(source.getEntity() instanceof Player player)) return;
        if (source.getEntity() == event.getEntity()) return;
        if (!(event.getEntity() instanceof net.minecraft.world.entity.LivingEntity target)) return;

        int count = countCharmItems(player, Moditems.Scepter_Of_Reverberation.get());
        if (count == 0) return;

        // === 冷却检查（用原版冷却系统，自带遮罩显示） ===
        if (player.getCooldowns().isOnCooldown(Moditems.Scepter_Of_Reverberation.get())) return;

        // 冷却 5 秒，吃冷却缩减
        float reduction = getCooldownReduction(player);
        int actualCooldown = (int) (100 * (1.0f - reduction));
        player.getCooldowns().addCooldown(Moditems.Scepter_Of_Reverberation.get(), actualCooldown);

        var level = target.level();

        // === 视觉效果：小型爆炸粒子 ===
        if (level instanceof ServerLevel serverLevel) {
            serverLevel.sendParticles(
                    net.minecraft.core.particles.ParticleTypes.EXPLOSION,
                    target.getX(), target.getY() + 0.5, target.getZ(),
                    1,
                    0.0, 0.0, 0.0,
                    0.0
            );
            serverLevel.sendParticles(
                    net.minecraft.core.particles.ParticleTypes.SMOKE,
                    target.getX(), target.getY() + 0.5, target.getZ(),
                    12,
                    0.3, 0.3, 0.3,
                    0.02
            );
            serverLevel.playSound(
                    null,
                    target.getX(), target.getY(), target.getZ(),
                    net.minecraft.sounds.SoundEvents.GENERIC_EXPLODE,
                    net.minecraft.sounds.SoundSource.PLAYERS,
                    0.6F, 1.4F
            );
        }

        // === 伤害逻辑：以目标为中心，半径 1 格 ===
        net.minecraft.world.phys.AABB area = new net.minecraft.world.phys.AABB(
                target.getX() - 1.0, target.getY() - 1.0, target.getZ() - 1.0,
                target.getX() + 1.0, target.getY() + 1.0, target.getZ() + 1.0
        );

        var nearbyEntities = level.getEntitiesOfClass(
                net.minecraft.world.entity.LivingEntity.class,
                area
        );

        for (net.minecraft.world.entity.LivingEntity entity : nearbyEntities) {
            // 跳过技能发起者自己
            if (entity == player) continue;

            // 如果是玩家 → 检查游戏规则
            if (!isAoeTargetValid(player, entity)) continue;

            // 过护甲的 28 点伤害（通过护甲计算）
            entity.invulnerableTime = 0;
            hurtThroughArmor(entity, 28.0F, player);
        }
    }

    private void onMaskOfAgonyHit(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        var source = event.getSource();
        if (!(source.getEntity() instanceof Player player)) return;
        if (source.getEntity() == event.getEntity()) return;
        if (!(event.getEntity() instanceof net.minecraft.world.entity.LivingEntity target)) return;
        if (target.isDeadOrDying()) return;

        int count = countCharmItems(player, Moditems.Mask_Of_Agony.get());
        if (count == 0) return;

        // 施加"折磨"效果，持续 4 秒（80 tick），每秒触发一次
        target.addEffect(new MobEffectInstance(ModEffects.AGONY, 80, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));
    }

    private void onStaveOfSorceryHit(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        var source = event.getSource();
        if (!(source.getEntity() instanceof Player player)) return;
        if (source.getEntity() == event.getEntity()) return;

        int count = countCharmItems(player, Moditems.Stave_Of_Sorcery.get());
        if (count == 0) return;

        long currentTime = player.level().getGameTime();

        // 读取当前 buff 状态
        long buffEnd = player.getPersistentData().getLong("stave_of_sorcery_buff_end");
        int strengthLevel = player.getPersistentData().getInt("stave_of_sorcery_strength_level");

        if (currentTime < buffEnd) {
            // buff 期间，力量等级 +1（上限 15）
            strengthLevel = Math.min(strengthLevel + 1, 15);
        } else {
            // buff 过期，重新开始
            strengthLevel = 1;
        }

        // 记录新的 buff 结束时间（3 秒 = 60 tick）
        player.getPersistentData().putLong("stave_of_sorcery_buff_end", currentTime + 60);
        player.getPersistentData().putInt("stave_of_sorcery_strength_level", strengthLevel);

        // 速度 II 持续 3 秒
        player.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 60, 1, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));
        // 力量 N 持续 3 秒（amplifier = N - 1）
        player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 60, strengthLevel - 1, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));
    }

    private void onProphecyOfTimeTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return;

        int count = countCharmItems(player, Moditems.Prophecy_Of_Time.get());
        if (count == 0) return;

        int currentLevel = player.experienceLevel;

        // === 1. 检测经验等级提升 → 触发英勇奖赏 ===
        boolean hasRecord = player.getPersistentData().contains("prophecy_last_level");
        int lastLevel = player.getPersistentData().getInt("prophecy_last_level");
        if (hasRecord && currentLevel > lastLevel) {
            heroReward(player, count);
        }
        player.getPersistentData().putInt("prophecy_last_level", currentLevel);

        // === 2. 30 级后每 45 秒触发一次（用原版冷却显示遮罩） ===
        if (currentLevel >= 30) {
            boolean cycleActive = player.getPersistentData().getBoolean("prophecy_cycle_active");

            if (!cycleActive) {
                // 首次进入 30 级 → 启动 45 秒计时（遮罩开始倒数）
                player.getPersistentData().putBoolean("prophecy_cycle_active", true);
                player.getCooldowns().addCooldown(Moditems.Prophecy_Of_Time.get(), 900);
            } else if (!player.getCooldowns().isOnCooldown(Moditems.Prophecy_Of_Time.get())) {
                // 冷却刚走完 → 触发奖赏 + 重新开始 45 秒
                heroReward(player, count);
                player.getCooldowns().addCooldown(Moditems.Prophecy_Of_Time.get(), 900);
            }
        } else {
            // 低于 30 级 → 停止周期，清掉遮罩
            if (player.getPersistentData().getBoolean("prophecy_cycle_active")) {
                player.getPersistentData().putBoolean("prophecy_cycle_active", false);
                player.getCooldowns().removeCooldown(Moditems.Prophecy_Of_Time.get());
            }
        }
    }

    private void heroReward(Player player, int count) {
        // 回复 20% 最大生命值
        float healAmount = player.getMaxHealth() * 0.20f * count;
        if (healAmount > 0) {
            player.heal(healAmount);
        }

        // 回复 20% 饱食度（20 * 0.2 = 4 点/个）
        int foodToAdd = Math.round(20 * 0.20f * count);
        restoreFood(player, foodToAdd);
    }

    private void onBreakthroughRobeTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return;
        if (player.tickCount % 20 != 0) return; // 每秒重算一次

        var attackAttr = player.getAttribute(net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE);
        if (attackAttr == null) return;

        net.minecraft.resources.ResourceLocation passiveId =
                net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(MOD_ID, "breakthrough_robe_silk_attack_damage");

        // 先移除旧的被动，避免叠加
        attackAttr.removeModifier(passiveId);

        int count = countCharmItems(player, Moditems.Breakthrough_Robe.get());
        if (count == 0) return;

        // 破茧：2% 最大生命值 → 攻击力，上限 100（每个独立）
        double maxHp = player.getMaxHealth();
        double bonus = Math.min(maxHp * 0.02, 100.0) * count;

        if (bonus > 0) {
            attackAttr.addTransientModifier(new AttributeModifier(
                    passiveId,
                    bonus,
                    AttributeModifier.Operation.ADD_VALUE
            ));
        }
    }

    private void onTomeOfWisdomDealtDamage(net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent event) {
        var source = event.getSource();
        if (!(source.getEntity() instanceof Player player)) return;
        if (source.getEntity() == event.getEntity()) return;

        int count = countCharmItems(player, Moditems.Tome_Of_Wisdom.get());
        if (count == 0) return;

        double attack = player.getAttributeValue(net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE);
        int steps = (int) Math.floor(attack / 10.0);
        if (steps <= 0) return;

        // 每 10 点攻击力 +0.5% 伤害
        float bonus = steps * 0.005f * count;
        event.setAmount(event.getAmount() * (1.0f + bonus));
    }

    private void onTomeOfWisdomTakeDamage(net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent event) {
        if (!(event.getEntity() instanceof Player player)) return;
        if (player.level().isClientSide()) return;

        int count = countCharmItems(player, Moditems.Tome_Of_Wisdom.get());
        if (count == 0) return;

        double attack = player.getAttributeValue(net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE);
        int steps = (int) Math.floor(attack / 10.0);
        if (steps <= 0) return;

        // 每 10 点攻击力 -0.5% 受伤
        float reduction = steps * 0.005f * count;
        // 上限 90%（防止无敌）
        reduction = Math.min(reduction, 0.9f);
        event.setAmount(event.getAmount() * (1.0f - reduction));
    }

    private void onFrostStaffHit(net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent event) {
        var source = event.getSource();
        if (!(source.getEntity() instanceof Player player)) return;
        if (source.getEntity() == event.getEntity()) return;
        if (!(event.getEntity() instanceof net.minecraft.world.entity.LivingEntity target)) return;

        int count = countCharmItems(player, Moditems.Frost_Staff.get());
        if (count == 0) return;

        // 被动-凝冰：缓慢 I，持续 2 秒（40 tick）
        target.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 40, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));

        // 被动-冻伤：额外 15 点伤害（过护甲），3 秒冷却
        if (!player.getCooldowns().isOnCooldown(Moditems.Frost_Staff.get())) {
            player.getCooldowns().addCooldown(Moditems.Frost_Staff.get(), 60);

            // 直接加 15 点（会和其他伤害一起过护甲）
            event.setAmount(event.getAmount() + 15.0f * count);
        }
    }

    private void onSpikemailReflect(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        if (!(event.getEntity() instanceof Player player)) return;
        if (player.level().isClientSide()) return;

        // 检查反刺状态是否激活
        long currentTime = player.level().getGameTime();
        long reflectEnd = player.getPersistentData().getLong("spikemail_reflect_end");
        if (currentTime >= reflectEnd) return;

        // 检查饰品
        int count = countCharmItems(player, Moditems.Spikemail.get());
        if (count == 0) return;

        // 获取攻击者
        var source = event.getSource();
        if (!(source.getEntity() instanceof net.minecraft.world.entity.LivingEntity attacker)) return;
        if (attacker == player) return;

        // 反弹 35% 实际受到的伤害（伤害后），用 magic 绕过护甲
        float reflectDamage = event.getNewDamage() * 0.35f * count;
        if (reflectDamage > 0) {
            attacker.invulnerableTime = 0;
            attacker.setLastHurtByPlayer(player);   // 反伤击杀算你的
            attacker.hurt(attacker.damageSources().magic(), reflectDamage);
        }
    }

    private void onBloodRageHit(net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent event) {
        var source = event.getSource();
        if (!(source.getEntity() instanceof Player player)) return;
        if (source.getEntity() == event.getEntity()) return;
        if (!(event.getEntity() instanceof net.minecraft.world.entity.LivingEntity target)) return;
        if (target.isDeadOrDying()) return;

        int count = countCharmItems(player, Moditems.Blood_Rage.get());
        if (count == 0) return;

        // 1 秒独立冷却（用 persistentData，不占用 getCooldowns）
        long currentTime = player.level().getGameTime();
        long lastHit = player.getPersistentData().getLong("blood_rage_passive_cooldown");
        if (currentTime - lastHit < 20) return;
        player.getPersistentData().putLong("blood_rage_passive_cooldown", currentTime);

        // 额外伤害：1.5% 最大生命值（HP < 50% 时为 3%）
        float maxHealth = player.getMaxHealth();
        float ratio = (player.getHealth() < maxHealth * 0.5f) ? 0.03f : 0.015f;
        float bonusDamage = maxHealth * ratio * count;

        event.setAmount(event.getAmount() + bonusDamage);
    }

    private void onFrostImpactDebuff(net.neoforged.neoforge.event.entity.living.MobEffectEvent.Added event) {
        if (!(event.getEntity() instanceof Player player)) return;
        if (player.level().isClientSide()) return;

        // 只对负面效果（HARMFUL）触发
        if (event.getEffectInstance().getEffect().value().getCategory() != net.minecraft.world.effect.MobEffectCategory.HARMFUL) return;

        int count = countCharmItems(player, Moditems.Frost_Impact.get());
        if (count == 0) return;

        // 1 秒独立冷却（用 persistentData，不占用 getCooldowns）
        long currentTime = player.level().getGameTime();
        long lastTime = player.getPersistentData().getLong("frost_impact_shield_cooldown");
        if (currentTime - lastTime < 20) return;
        player.getPersistentData().putLong("frost_impact_shield_cooldown", currentTime);

        // 获得 10% 当前生命值的伤害吸收，持续 5 秒（100 tick）
        float absorptionAmount = player.getHealth() * 0.10f * count;
        int amplifier = (int) Math.ceil(absorptionAmount / 4.0) - 1;
        if (amplifier < 0) amplifier = 0;
        player.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 100, amplifier, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));
    }

    private void onDragonsRageHit(net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent event) {
        var source = event.getSource();
        if (!(source.getEntity() instanceof Player player)) return;
        if (source.getEntity() == event.getEntity()) return;
        if (!(event.getEntity() instanceof net.minecraft.world.entity.LivingEntity target)) return;
        if (target.isDeadOrDying()) return;

        int count = countCharmItems(player, Moditems.Dragons_Rage.get());
        if (count == 0) return;

        // 3 秒冷却，用原版冷却显示遮罩
        if (player.getCooldowns().isOnCooldown(Moditems.Dragons_Rage.get())) return;
        float reduction = getCooldownReduction(player);
        int actualCooldown = (int) (60 * (1.0f - reduction));
        player.getCooldowns().addCooldown(Moditems.Dragons_Rage.get(), actualCooldown);

        // 额外伤害：玩家最大生命值的 5.5%（过护甲）
        float bonusDamage = player.getMaxHealth() * 0.055f * count;
        event.setAmount(event.getAmount() + bonusDamage);

        // 恢复伤害量的 50%
        float healAmount = bonusDamage * 0.5f;
        if (healAmount > 0) {
            player.heal(healAmount);
        }
    }

    private void onRedLotusCapeTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return;

        int count = countCharmItems(player, Moditems.Red_Lotus_Cape.get());
        if (count == 0) return;

        // 每秒（20 tick）触发一次
        if (player.tickCount == 0 || player.tickCount % 20 != 0) return;

        // 伤害：玩家（自己）最大生命值 × 1.5%
        float damage = player.getMaxHealth() * 0.015f * count;

        // 以自身为中心，半径 2 格
        net.minecraft.world.phys.AABB area = new net.minecraft.world.phys.AABB(
                player.getX() - 2.0, player.getY() - 2.0, player.getZ() - 2.0,
                player.getX() + 2.0, player.getY() + 2.0, player.getZ() + 2.0
        );

        var nearbyEntities = player.level().getEntitiesOfClass(
                net.minecraft.world.entity.LivingEntity.class,
                area
        );

        for (net.minecraft.world.entity.LivingEntity entity : nearbyEntities) {
            // 跳过玩家自己
            if (entity == player) continue;

            // 如果是玩家 → 检查游戏规则
            if (!isAoeTargetValid(player, entity)) continue;

            // 业炎伤害（魔法伤害，无视护甲）
            entity.invulnerableTime = 0;
            hurtThroughArmor(entity, damage, player);

            // 施加"重伤"效果，持续 3 秒（60 tick）
            entity.addEffect(new MobEffectInstance(ModEffects.GRIEVOUS_WOUNDS, 60, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));
        }
    }

    private void onOverlordsPlatemailHurt(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        if (!(event.getEntity() instanceof Player player)) return;
        if (player.level().isClientSide()) return;

        // 记录最后一次受伤时间（用于复苏判断）
        long currentTime = player.level().getGameTime();
        player.getPersistentData().putLong("overlords_platemail_last_hurt", currentTime);
    }

    private void onOverlordsPlatemailTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return;

        int count = countCharmItems(player, Moditems.Overlords_Platemail.get());
        if (count == 0) return;

        // 每秒（20 tick）触发一次
        if (player.tickCount == 0 || player.tickCount % 20 != 0) return;

        // 检查 2 秒内（40 tick）是否受伤
        long currentTime = player.level().getGameTime();
        long lastHurt = player.getPersistentData().getLong("overlords_platemail_last_hurt");
        boolean safe = (currentTime - lastHurt) >= 40;   // 距离上次受伤 ≥ 2 秒

        // 恢复量：0.5% 最大生命值（安全时翻倍）
        float ratio = safe ? 0.01f : 0.005f;
        float healAmount = player.getMaxHealth() * ratio * count;

        if (healAmount > 0) {
            player.heal(healAmount);
        }
    }

    private void onDawnlightHit(net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent event) {
        var source = event.getSource();
        if (!(source.getEntity() instanceof Player player)) return;
        if (source.getEntity() == event.getEntity()) return;
        if (!(event.getEntity() instanceof net.minecraft.world.entity.LivingEntity target)) return;
        if (target.isDeadOrDying()) return;

        int count = countCharmItems(player, Moditems.Dawnlight.get());
        if (count == 0) return;

        // 13 秒冷却，用原版冷却显示遮罩
        if (player.getCooldowns().isOnCooldown(Moditems.Dawnlight.get())) return;
        float reduction = getCooldownReduction(player);
        int actualCooldown = (int) (260 * (1.0f - reduction));
        player.getCooldowns().addCooldown(Moditems.Dawnlight.get(), actualCooldown);

        // 基础吸收量：25 + 4% 佩戴者最大生命值
        float baseAbsorption = (25.0f + player.getMaxHealth() * 0.04f) * count;

        // 找 3 格内血量最低的友方（玩家或自己驯服的生物，排除自己）
        net.minecraft.world.entity.LivingEntity lowestAlly = null;
        float lowestHealth = Float.MAX_VALUE;

        for (var ally : getAllies(player, 3.0)) {
            if (ally == player) continue;
            if (ally.getHealth() < lowestHealth) {
                lowestHealth = ally.getHealth();
                lowestAlly = ally;
            }
        }

        // 附近没有玩家 → 吸收量提升 50%
        float absorptionAmount;
        if (lowestAlly == null) {
            absorptionAmount = baseAbsorption * 1.5f;
            // 只给自己
            applyAbsorption(player, absorptionAmount);
        } else {
            absorptionAmount = baseAbsorption;
            // 给自己和最低血量的玩家
            applyAbsorption(player, absorptionAmount);
            applyAbsorption(lowestAlly, absorptionAmount);
        }
    }

    private void applyAbsorption(net.minecraft.world.entity.LivingEntity target, float amount) {
        if (amount <= 0) return;
        int amplifier = (int) Math.ceil(amount / 4.0) - 1;
        if (amplifier < 0) amplifier = 0;
        target.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 60, amplifier, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));
    }

    private void onOminousPremonitionHit(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        if (!(event.getEntity() instanceof Player player)) return;
        if (player.level().isClientSide()) return;

        // 检查自己是否佩戴该饰品
        int count = countCharmItems(player, Moditems.Ominous_Premonition.get());
        if (count == 0) return;

        // 获取攻击者
        var source = event.getSource();
        if (!(source.getEntity() instanceof net.minecraft.world.entity.LivingEntity attacker)) return;
        if (attacker == player) return;

        // 施加缓慢 I，持续 3 秒（60 tick）
        attacker.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 60, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));

        // 降低攻击者 40% 攻击速度（固定修饰符 ID，不叠加）
        var atkSpeedAttr = attacker.getAttribute(net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_SPEED);
        if (atkSpeedAttr != null) {
            net.minecraft.resources.ResourceLocation id =
                    net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(MOD_ID, "ominous_premonition_slow");
            atkSpeedAttr.removeModifier(id);
            atkSpeedAttr.addTransientModifier(new AttributeModifier(
                    id,
                    -0.40,
                    AttributeModifier.Operation.ADD_MULTIPLIED_BASE
            ));
        }

        // 记录 buff 结束时间到攻击者的 persistentData
        long currentTime = attacker.level().getGameTime();
        attacker.getPersistentData().putLong("ominous_premonition_end", currentTime + 60);
    }

    private void onOminousPremonitionTick(net.neoforged.neoforge.event.tick.EntityTickEvent.Post event) {
        var entity = event.getEntity();
        if (entity.level().isClientSide()) return;
        if (!(entity instanceof net.minecraft.world.entity.LivingEntity living)) return;

        // 检查是否有待移除的减速
        if (!living.getPersistentData().contains("ominous_premonition_end")) return;

        long endTime = living.getPersistentData().getLong("ominous_premonition_end");
        long currentTime = living.level().getGameTime();
        if (currentTime < endTime) return;

        // buff 已过期 → 移除攻击速度修饰符
        var atkSpeedAttr = living.getAttribute(net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_SPEED);
        if (atkSpeedAttr != null) {
            atkSpeedAttr.removeModifier(
                    net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(MOD_ID, "ominous_premonition_slow")
            );
        }
        living.getPersistentData().remove("ominous_premonition_end");
    }

    private void onSirensCloakTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return;

        int count = countCharmItems(player, Moditems.Sirens_Cloak.get());
        if (count == 0) return;

        // === 魔女：每秒（20 tick）重算护甲转化 ===
        if (player.tickCount % 20 == 0) {
            var armorAttr = player.getAttribute(net.minecraft.world.entity.ai.attributes.Attributes.ARMOR);
            if (armorAttr != null) {
                net.minecraft.resources.ResourceLocation witchId =
                        net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(MOD_ID, "sirens_cloak_witch_armor");

                // 先移除旧的，避免叠加
                armorAttr.removeModifier(witchId);

                // 读取当前护甲韧性（不含魔女被动）
                double toughness = player.getAttributeValue(net.minecraft.world.entity.ai.attributes.Attributes.ARMOR_TOUGHNESS);
                double bonus = toughness * 0.15 * count;

                if (bonus > 0) {
                    armorAttr.addTransientModifier(new AttributeModifier(
                            witchId,
                            bonus,
                            AttributeModifier.Operation.ADD_VALUE
                    ));
                }
            }
        }

        // === 迷雾：每 15 秒（300 tick）触发一次 ===
        if (!player.getCooldowns().isOnCooldown(Moditems.Sirens_Cloak.get())) {
            // 冷却 15 秒，吃冷却缩减（用原版冷却显示遮罩）
            float reduction = getCooldownReduction(player);
            int actualCooldown = (int) (300 * (1.0f - reduction));
            player.getCooldowns().addCooldown(Moditems.Sirens_Cloak.get(), actualCooldown);

            // 吸收量：40 + 7% 最大生命值（每个独立）
            float absorptionAmount = (40.0f + player.getMaxHealth() * 0.07f) * count;
            int amplifier = (int) Math.ceil(absorptionAmount / 4.0) - 1;
            if (amplifier < 0) amplifier = 0;

            // 持续 15 秒（300 tick），和冷却一致，防止拖时间叠加
            player.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 300, amplifier, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));
        }
    }

    private void onGlacialBucklerHurt(net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent event) {
        if (!(event.getEntity() instanceof Player player)) return;
        if (player.level().isClientSide()) return;

        int count = countCharmItems(player, Moditems.Glacial_Buckler.get());
        if (count == 0) return;

        // 判断是否触发：单次伤害 > 当前生命值的 10%
        float currentHealth = player.getHealth();
        if (event.getAmount() <= currentHealth * 0.10f) return;

        // 2 秒冷却，用原版冷却显示遮罩
        if (player.getCooldowns().isOnCooldown(Moditems.Glacial_Buckler.get())) return;
        float reduction = getCooldownReduction(player);
        int actualCooldown = (int) (40 * (1.0f - reduction));
        player.getCooldowns().addCooldown(Moditems.Glacial_Buckler.get(), actualCooldown);

        // 获取攻击者
        var source = event.getSource();
        if (!(source.getEntity() instanceof net.minecraft.world.entity.LivingEntity attacker)) return;
        if (attacker == player) return;

        // === 视觉效果：小型爆炸粒子 ===
        if (attacker.level() instanceof ServerLevel serverLevel) {
            serverLevel.sendParticles(
                    net.minecraft.core.particles.ParticleTypes.EXPLOSION,
                    attacker.getX(), attacker.getY() + 0.5, attacker.getZ(),
                    1, 0.0, 0.0, 0.0, 0.0
            );
            serverLevel.sendParticles(
                    net.minecraft.core.particles.ParticleTypes.SMOKE,
                    attacker.getX(), attacker.getY() + 0.5, attacker.getZ(),
                    10, 0.3, 0.3, 0.3, 0.02
            );
            serverLevel.playSound(
                    null,
                    attacker.getX(), attacker.getY(), attacker.getZ(),
                    net.minecraft.sounds.SoundEvents.GENERIC_EXPLODE,
                    net.minecraft.sounds.SoundSource.PLAYERS,
                    0.6F, 1.6F
            );
        }

        // === 伤害逻辑：以攻击者为中心，半径 1 格 ===
        net.minecraft.world.phys.AABB area = new net.minecraft.world.phys.AABB(
                attacker.getX() - 1.0, attacker.getY() - 1.0, attacker.getZ() - 1.0,
                attacker.getX() + 1.0, attacker.getY() + 1.0, attacker.getZ() + 1.0
        );

        var nearbyEntities = attacker.level().getEntitiesOfClass(
                net.minecraft.world.entity.LivingEntity.class,
                area
        );

        for (net.minecraft.world.entity.LivingEntity entity : nearbyEntities) {
            // 跳过技能发起者自己
            if (entity == player) continue;

            // 如果是玩家 → 检查游戏规则
            if (!isAoeTargetValid(player, entity)) continue;

            // 26 点伤害（通过护甲计算）
            entity.invulnerableTime = 0;
            hurtThroughArmor(entity, 26.0F * count, player);

            // 降低 15% 攻速（固定修饰符 ID，不叠加）
            var atkSpeedAttr = entity.getAttribute(net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_SPEED);
            if (atkSpeedAttr != null) {
                net.minecraft.resources.ResourceLocation id =
                        net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(MOD_ID, "glacial_buckler_slow");
                atkSpeedAttr.removeModifier(id);
                atkSpeedAttr.addTransientModifier(new AttributeModifier(
                        id,
                        -0.15,
                        AttributeModifier.Operation.ADD_MULTIPLIED_BASE
                ));
            }

            // 施加减速（缓慢 II = amplifier 1），持续 2 秒
            entity.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 40, 1, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));

            // 记录结束时间到实体的 persistentData
            long currentTime = entity.level().getGameTime();
            entity.getPersistentData().putLong("glacial_buckler_end", currentTime + 40);
        }
    }

    private void onGlacialBucklerTick(net.neoforged.neoforge.event.tick.EntityTickEvent.Post event) {
        var entity = event.getEntity();
        if (entity.level().isClientSide()) return;
        if (!(entity instanceof net.minecraft.world.entity.LivingEntity living)) return;

        if (!living.getPersistentData().contains("glacial_buckler_end")) return;

        long endTime = living.getPersistentData().getLong("glacial_buckler_end");
        long currentTime = living.level().getGameTime();
        if (currentTime < endTime) return;

        // 移除攻速修饰符
        var atkSpeedAttr = living.getAttribute(net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_SPEED);
        if (atkSpeedAttr != null) {
            atkSpeedAttr.removeModifier(
                    net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(MOD_ID, "glacial_buckler_slow")
            );
        }
        living.getPersistentData().remove("glacial_buckler_end");
    }

    private void onSageSanctuaryRevive(net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent event) {
        if (!(event.getEntity() instanceof Player player)) return;
        if (player.level().isClientSide()) return;

        // 是否致命伤害
        if (player.getHealth() - event.getAmount() > 0) return;

        int count = countCharmItems(player, Moditems.Sages_Sanctuary.get());
        if (count == 0) return;

        // 冷却检查（原版冷却自带遮罩）
        if (player.getCooldowns().isOnCooldown(Moditems.Sages_Sanctuary.get())) return;

        // 取消致命伤害
        event.setCanceled(true);
        player.setHealth(1.0F);

        // 冷却 150 秒（吃冷却缩减）
        float reduction = getCooldownReduction(player);
        int actualCooldown = (int) (3000 * (1.0f - reduction));
        player.getCooldowns().addCooldown(Moditems.Sages_Sanctuary.get(), actualCooldown);

        // 状态持续 2 秒 = 40 tick
        long currentTime = player.level().getGameTime();
        player.getPersistentData().putLong("sage_sanctuary_end", currentTime + 40);

        // 抗性提升 V（amplifier 4），持续 2 秒
        player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 4, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));

        // 移速归零（无法移动）
        var speedAttr = player.getAttribute(net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED);
        if (speedAttr != null) {
            net.minecraft.resources.ResourceLocation id =
                    net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(MOD_ID, "sage_sanctuary_immobile");
            speedAttr.removeModifier(id);
            speedAttr.addTransientModifier(new AttributeModifier(
                    id, -1.0, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL
            ));
        }

        // 蓝黄粒子 + 复活图腾音效
        if (player.level() instanceof ServerLevel serverLevel) {
            // 蓝色粒子
            serverLevel.sendParticles(
                    new DustParticleOptions(new Vector3f(0.2f, 0.4f, 1.0f), 1.0f),
                    player.getX(), player.getY() + 1.0, player.getZ(),
                    60, 0.5, 0.7, 0.5, 0.05
            );
            // 黄色粒子
            serverLevel.sendParticles(
                    new DustParticleOptions(new Vector3f(1.0f, 1.0f, 0.2f), 1.0f),
                    player.getX(), player.getY() + 1.0, player.getZ(),
                    40, 0.4, 0.6, 0.4, 0.03
            );
        }
        player.level().playSound(null, player.getX(), player.getY(), player.getZ(),
                SoundEvents.TOTEM_USE, SoundSource.PLAYERS, 1.0F, 1.0F);
    }

    private void onSageSanctuaryTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return;

        long endTime = player.getPersistentData().getLong("sage_sanctuary_end");
        if (endTime <= 0) return;

        long currentTime = player.level().getGameTime();
        if (currentTime < endTime) return;

        // 状态结束
        player.getPersistentData().remove("sage_sanctuary_end");

        // 移除移速归零
        var speedAttr = player.getAttribute(net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED);
        if (speedAttr != null) {
            speedAttr.removeModifier(
                    net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(MOD_ID, "sage_sanctuary_immobile")
            );
        }

        // 恢复 150 点生命值
        player.heal(150.0F);
    }

    private void onSageSanctuaryAttack(net.neoforged.neoforge.event.entity.player.AttackEntityEvent event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return;

        long currentTime = player.level().getGameTime();
        long endTime = player.getPersistentData().getLong("sage_sanctuary_end");
        if (endTime > 0 && currentTime < endTime) {
            event.setCanceled(true);
        }
    }

    private void onCuirassOfSavageryHurt(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        if (!(event.getEntity() instanceof Player player)) return;
        if (player.level().isClientSide()) return;

        int count = countCharmItems(player, Moditems.Cuirass_Of_Savagery.get());
        if (count == 0) return;

        long currentTime = player.level().getGameTime();
        long buffEnd = player.getPersistentData().getLong("cuirass_savagery_buff_end");
        int stacks = player.getPersistentData().getInt("cuirass_savagery_stacks");

        // buff 过期就重置层数
        if (currentTime >= buffEnd) {
            stacks = 0;
        }

        // 叠层（上限 10），刷新 buff 结束时间（3 秒 = 60 tick）
        stacks = Math.min(stacks + 1, 10);
        player.getPersistentData().putInt("cuirass_savagery_stacks", stacks);
        player.getPersistentData().putLong("cuirass_savagery_buff_end", currentTime + 60);

        // 更新移速修饰符
        updateCuirassOfSavageryModifiers(player, stacks);
    }

    private void onCuirassOfSavageryTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return;

        int stacks = player.getPersistentData().getInt("cuirass_savagery_stacks");
        if (stacks == 0) return;

        long currentTime = player.level().getGameTime();
        long buffEnd = player.getPersistentData().getLong("cuirass_savagery_buff_end");
        if (currentTime < buffEnd) return;

        // buff 过期 → 清零层数、移除修饰符
        player.getPersistentData().putInt("cuirass_savagery_stacks", 0);
        updateCuirassOfSavageryModifiers(player, 0);
    }

    private void updateCuirassOfSavageryModifiers(Player player, int stacks) {
        var speedAttr = player.getAttribute(net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED);
        if (speedAttr != null) {
            net.minecraft.resources.ResourceLocation id =
                    net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(MOD_ID, "cuirass_savagery_speed");
            speedAttr.removeModifier(id);
            if (stacks > 0) {
                speedAttr.addTransientModifier(new AttributeModifier(
                        id,
                        stacks * 0.01,
                        AttributeModifier.Operation.ADD_MULTIPLIED_BASE
                ));
            }
        }
    }

    private void onCuirassOfSavageryDamage(net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent event) {
        var source = event.getSource();
        if (!(source.getEntity() instanceof Player player)) return;
        if (source.getEntity() == event.getEntity()) return;

        int count = countCharmItems(player, Moditems.Cuirass_Of_Savagery.get());
        if (count == 0) return;

        long currentTime = player.level().getGameTime();
        long buffEnd = player.getPersistentData().getLong("cuirass_savagery_buff_end");
        if (currentTime >= buffEnd) return;

        int stacks = player.getPersistentData().getInt("cuirass_savagery_stacks");
        if (stacks <= 0) return;

        // 每层 +1% 伤害
        float multiplier = 1.0f + stacks * 0.01f * count;
        event.setAmount(event.getAmount() * multiplier);
    }

    private void onLongnightGuardianHurt(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        if (!(event.getEntity() instanceof Player player)) return;
        if (player.level().isClientSide()) return;

        int count = countCharmItems(player, Moditems.Longnight_Guardian.get());
        if (count == 0) return;

        long now = player.level().getGameTime();
        long startTime = player.getPersistentData().getLong("longnight_damage_start");
        float accum = player.getPersistentData().getFloat("longnight_damage_accum");

        // 3 秒窗口过期 → 重置
        if (startTime == 0 || now - startTime > 60) {
            accum = 0;
            startTime = now;
        }

        accum += event.getNewDamage();
        player.getPersistentData().putLong("longnight_damage_start", startTime);
        player.getPersistentData().putFloat("longnight_damage_accum", accum);

        // 累积伤害未达阈值 25% 最大生命值
        if (accum < player.getMaxHealth() * 0.25f * count) return;

        // 检查冷却
        if (player.getCooldowns().isOnCooldown(Moditems.Longnight_Guardian.get())) return;

        // 冷却 7 秒（吃冷却缩减），有遮罩
        float reduction = getCooldownReduction(player);
        int actualCooldown = (int) (140 * (1.0f - reduction));
        player.getCooldowns().addCooldown(Moditems.Longnight_Guardian.get(), actualCooldown);

        // 回复 10% 最大生命值
        player.heal(player.getMaxHealth() * 0.10f * count);

        // 减速减免 buff，持续 3 秒（60 tick）
        player.getPersistentData().putLong("longnight_slow_resist_end", now + 60);

        // 重置累积
        player.getPersistentData().putFloat("longnight_damage_accum", 0);
        player.getPersistentData().putLong("longnight_damage_start", now);
    }

    private void onLongnightGuardianSlowResist(net.neoforged.neoforge.event.entity.living.MobEffectEvent.Applicable event) {
        if (!(event.getEntity() instanceof Player player)) return;
        if (player.level().isClientSide()) return;

        // 只处理缓慢
        if (event.getEffectInstance().getEffect() != MobEffects.MOVEMENT_SLOWDOWN) return;

        // 检查减速减免是否激活
        long endTime = player.getPersistentData().getLong("longnight_slow_resist_end");
        if (player.level().getGameTime() >= endTime) return;

        // 防止递归
        if (player.getPersistentData().getBoolean("longnight_resisting")) return;

        int originalDuration = event.getEffectInstance().getDuration();
        int newDuration = originalDuration / 2;

        // 取消原效果
        event.setResult(net.neoforged.neoforge.event.entity.living.MobEffectEvent.Applicable.Result.DO_NOT_APPLY);

        // 用减半的持续时间重新施加
        player.getPersistentData().putBoolean("longnight_resisting", true);
        player.addEffect(new MobEffectInstance(
                MobEffects.MOVEMENT_SLOWDOWN,
                newDuration,
                event.getEffectInstance().getAmplifier(),
                false, false
        ));
        player.getPersistentData().remove("longnight_resisting");
    }

    private void onIceMarkGripHit(net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent event) {
        var source = event.getSource();
        if (!(source.getEntity() instanceof Player player)) return;
        if (source.getEntity() == event.getEntity()) return;
        if (!(event.getEntity() instanceof net.minecraft.world.entity.LivingEntity target)) return;
        if (target.isDeadOrDying()) return;

        int count = countCharmItems(player, Moditems.Ice_Mark_Grip.get());
        if (count == 0) return;

        // 2 秒冷却，用原版冷却显示遮罩
        if (player.getCooldowns().isOnCooldown(Moditems.Ice_Mark_Grip.get())) return;
        float reduction = getCooldownReduction(player);
        int actualCooldown = (int) (40 * (1.0f - reduction));
        player.getCooldowns().addCooldown(Moditems.Ice_Mark_Grip.get(), actualCooldown);

        var level = target.level();

        // === 视觉效果：小型爆炸粒子 ===
        if (level instanceof ServerLevel serverLevel) {
            serverLevel.sendParticles(
                    net.minecraft.core.particles.ParticleTypes.EXPLOSION,
                    target.getX(), target.getY() + 0.5, target.getZ(),
                    1, 0.0, 0.0, 0.0, 0.0
            );
            serverLevel.sendParticles(
                    net.minecraft.core.particles.ParticleTypes.SMOKE,
                    target.getX(), target.getY() + 0.5, target.getZ(),
                    12, 0.3, 0.3, 0.3, 0.02
            );
            serverLevel.playSound(
                    null,
                    target.getX(), target.getY(), target.getZ(),
                    net.minecraft.sounds.SoundEvents.GENERIC_EXPLODE,
                    net.minecraft.sounds.SoundSource.PLAYERS,
                    0.6F, 1.6F
            );
        }

        // === 伤害逻辑：以目标为中心，半径 1 格 ===
        net.minecraft.world.phys.AABB area = new net.minecraft.world.phys.AABB(
                target.getX() - 1.0, target.getY() - 1.0, target.getZ() - 1.0,
                target.getX() + 1.0, target.getY() + 1.0, target.getZ() + 1.0
        );

        var nearbyEntities = level.getEntitiesOfClass(
                net.minecraft.world.entity.LivingEntity.class,
                area
        );

        for (net.minecraft.world.entity.LivingEntity entity : nearbyEntities) {
            // 跳过技能发起者自己
            if (entity == player) continue;

            // 如果是玩家 → 检查游戏规则
            if (!isAoeTargetValid(player, entity)) continue;

            // 28 点伤害（通过护甲计算）
            entity.invulnerableTime = 0;
            hurtThroughArmor(entity, 28.0F * count, player);

            // 施加缓慢 II（amplifier 1），持续 1 秒（20 tick）
            entity.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 20, 1, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));
        }
    }

    private void onGuardianRedemptionTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return;

        int count = countCharmItems(player, Moditems.Guardian_Redemption.get());
        if (count == 0) return;

        // === 守护光环：每 3 秒（60 tick）触发一次 ===
        if (player.tickCount != 0 && player.tickCount % 60 == 0) {
            // 治疗量：佩戴者最大生命值 × 0.6%（每个独立）
            float healAmount = player.getMaxHealth() * 0.006f * count;
            if (healAmount > 0) {
                // 治疗自己
                player.heal(healAmount);

                // 治疗 3 格内友方（玩家 + 自己驯服的生物）
                for (var ally : getAllies(player, 3.0)) {
                    if (ally != player) {
                        ally.heal(healAmount);
                    }
                }
            }
        }

        // === 游击：每 3 秒（60 tick）获得 5 经验 ===
        if (player.tickCount != 0 && player.tickCount % 60 == 0) {
            player.giveExperiencePoints(5 * count);
        }

        // === 游击：每 5 秒（100 tick）获得 2 个金粒 ===
        if (player.tickCount != 0 && player.tickCount % 100 == 0) {
            player.addItem(new net.minecraft.world.item.ItemStack(
                    net.minecraft.world.item.Items.GOLD_NUGGET, 2 * count));
        }
    }

    private void onGuardianWolfsprintTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return;

        int count = countCharmItems(player, Moditems.Guardian_Wolfsprint.get());
        if (count == 0) return;

        // === 守护光环：每 3 秒（60 tick）触发一次 ===
        if (player.tickCount != 0 && player.tickCount % 60 == 0) {
            // 治疗量：佩戴者最大生命值 × 0.6%（每个独立）
            float healAmount = player.getMaxHealth() * 0.006f * count;
            if (healAmount > 0) {
                // 治疗自己
                player.heal(healAmount);

                // 治疗 3 格内友方（玩家 + 自己驯服的生物）
                for (var ally : getAllies(player, 3.0)) {
                    if (ally != player) {
                        ally.heal(healAmount);
                    }
                }
            }
        }

        // === 游击：每 3 秒（60 tick）获得 5 经验 ===
        if (player.tickCount != 0 && player.tickCount % 60 == 0) {
            player.giveExperiencePoints(5 * count);
        }

        // === 游击：每 5 秒（100 tick）获得 2 个金粒 ===
        if (player.tickCount != 0 && player.tickCount % 100 == 0) {
            player.addItem(new net.minecraft.world.item.ItemStack(
                    net.minecraft.world.item.Items.GOLD_NUGGET, 2 * count));
        }
    }

    private void onGuardianRadianceTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return;

        int count = countCharmItems(player, Moditems.Guardian_Radiance.get());
        if (count == 0) return;

        // === 守护光环：每 3 秒（60 tick）触发一次 ===
        if (player.tickCount != 0 && player.tickCount % 60 == 0) {
            float healAmount = player.getMaxHealth() * 0.006f * count;
            if (healAmount > 0) {
                player.heal(healAmount);

                // 治疗 3 格内友方（玩家 + 自己驯服的生物）
                for (var ally : getAllies(player, 3.0)) {
                    if (ally != player) {
                        ally.heal(healAmount);
                    }
                }
            }
        }

        // === 游击：每 3 秒（60 tick）获得 5 经验 ===
        if (player.tickCount != 0 && player.tickCount % 60 == 0) {
            player.giveExperiencePoints(5 * count);
        }

        // === 游击：每 5 秒（100 tick）获得 2 个金粒 ===
        if (player.tickCount != 0 && player.tickCount % 100 == 0) {
            player.addItem(new net.minecraft.world.item.ItemStack(
                    net.minecraft.world.item.Items.GOLD_NUGGET, 2 * count));
        }
    }

    private void onCrimsonShadowRedemptionTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return;

        int count = countCharmItems(player, Moditems.Crimson_Shadow_Redemption.get());
        if (count == 0) return;

        // === 迅捷光环：每 5 秒（100 tick）触发一次 ===
        if (player.tickCount == 0 || player.tickCount % 100 != 0) return;

        // 1. 自己恢复 15 点饱食度
        restoreFood(player, 15);

        // 2. 3 格内友方（玩家 + 自己驯服的生物）：玩家回 7 点饱食度，全体获得速度 IV + 抗性 I
        for (var ally : getAllies(player, 3.0)) {
            if (ally == player) continue;

            if (ally instanceof Player p) {
                restoreFood(p, 7);
            }

            ally.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 200, 3, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()), player);
            ally.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 200, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()), player);
        }
    }

    private void onCrimsonShadowWolfsprintTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return;

        int count = countCharmItems(player, Moditems.Crimson_Shadow_Wolfsprint.get());
        if (count == 0) return;

        // === 迅捷光环：每 5 秒（100 tick）触发一次 ===
        if (player.tickCount == 0 || player.tickCount % 100 != 0) return;

        // 1. 自己恢复 15 点饱食度
        restoreFood(player, 15);

        // 2. 3 格内友方（玩家 + 自己驯服的生物）：玩家回 7 点饱食度，全体获得速度 IV + 抗性 I
        for (var ally : getAllies(player, 3.0)) {
            if (ally == player) continue;

            if (ally instanceof Player p) {
                restoreFood(p, 7);
            }

            ally.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 200, 3, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()), player);
            ally.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 200, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()), player);
        }
    }

    private void onSpearOfShojinHit(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        var source = event.getSource();
        if (!(source.getEntity() instanceof Player player)) return;
        if (source.getEntity() == event.getEntity()) return;

        int count = countCharmItems(player, Moditems.Spear_Of_Shojin.get());
        if (count == 0) return;

        // 每次攻击恢复 5 点饱食度（多个叠加）
        restoreFood(player, 5 * count);
    }

    private void onGiantSlayerHit(net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent event) {
        var source = event.getSource();
        if (!(source.getEntity() instanceof Player player)) return;
        if (source.getEntity() == event.getEntity()) return;
        if (!(event.getEntity() instanceof net.minecraft.world.entity.LivingEntity target)) return;

        int count = countCharmItems(player, Moditems.Giant_Slayer.get());
        if (count == 0) return;

        // 目标最大生命值 > 玩家最大生命值 → 额外 30% 伤害（每个独立叠加）
        if (target.getMaxHealth() > player.getMaxHealth()) {
            event.setAmount(event.getAmount() * (1.0f + 0.30f * count));
        }
    }

    private void onSteraksGageTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return;
        if (player.tickCount % 10 != 0) return; // 每 0.5 秒检查一次

        int count = countCharmItems(player, Moditems.Steraks_Gage.get());
        if (count == 0) return;

        // 检查是否低于 60% 生命值
        float health = player.getHealth();
        float maxHealth = player.getMaxHealth();
        if (health >= maxHealth * 0.6f) return;

        // 检查冷却
        if (player.getCooldowns().isOnCooldown(Moditems.Steraks_Gage.get())) return;

        // 获得 40% 最大生命值的伤害吸收（每个独立叠加），持续 4 秒
        float absorptionAmount = maxHealth * 0.40f * count;
        int amplifier = (int) Math.ceil(absorptionAmount / 4.0) - 1;
        if (amplifier < 0) amplifier = 0;
        player.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 80, amplifier, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));

        // 冷却 60 秒（吃冷却缩减），原版冷却自带遮罩
        float reduction = getCooldownReduction(player);
        int actualCooldown = (int) (1200 * (1.0f - reduction));
        player.getCooldowns().addCooldown(Moditems.Steraks_Gage.get(), actualCooldown);
    }

    private void onSteadfastHeartTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return;
        if (player.tickCount % 20 != 0) return; // 每秒检查一次

        int count = countCharmItems(player, Moditems.Steadfast_Heart.get());
        if (count == 0) return;

        // 判断血量：≥ 50% → 抗性 II；< 50% → 抗性 I
        boolean highHp = player.getHealth() >= player.getMaxHealth() * 0.5f;
        int amplifier = highHp ? 1 : 0;

        // 持续 40 tick（2 秒）→ 每 20 tick 刷新一次，中间不断档
        player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, amplifier, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));
    }

    /** 攻击命中 → 每个 Kraken's Wrath 堆栈 +1 层（上限 15） */
    private void onKrakensWrathHit(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        var source = event.getSource();
        if (!(source.getEntity() instanceof Player player)) return;
        if (source.getEntity() == event.getEntity()) return;

        var curiosOpt = CuriosApi.getCuriosInventory(player);
        if (curiosOpt.isEmpty()) return;
        var handlerOpt = curiosOpt.get().getStacksHandler("charm");
        if (handlerOpt.isEmpty()) return;

        var stacks = handlerOpt.get().getStacks();
        for (int i = 0; i < stacks.getSlots(); i++) {
            var stack = stacks.getStackInSlot(i);
            if (stack.is(Moditems.Krakens_Wrath.get())) {
                int current = stack.getOrDefault(ModDataComponents.ATTACK_STACKS.get(), 0);
                if (current < 15) {
                    stack.set(ModDataComponents.ATTACK_STACKS.get(), current + 1);
                }
            }
        }
    }

    /** 每秒重算动态属性（每层 3.5% 攻击力，满层 +15% 攻速） */
    private void onKrakensWrathTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return;
        if (player.tickCount % 20 != 0) return; // 每秒重算一次

        var attackAttr = player.getAttribute(net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE);
        var speedAttr = player.getAttribute(net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_SPEED);

        net.minecraft.resources.ResourceLocation atkId =
                net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(MOD_ID, "krakens_wrath_passive_attack");
        net.minecraft.resources.ResourceLocation spdId =
                net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(MOD_ID, "krakens_wrath_passive_speed");

        // 1. 先移除旧的被动，避免叠加
        if (attackAttr != null) attackAttr.removeModifier(atkId);
        if (speedAttr != null) speedAttr.removeModifier(spdId);

        // 2. 遍历所有 Kraken's Wrath，累加层数 + 统计满层个数
        int totalStacks = 0;
        int fullyStackedCount = 0;

        var curiosOpt = CuriosApi.getCuriosInventory(player);
        if (curiosOpt.isEmpty()) return;
        var handlerOpt = curiosOpt.get().getStacksHandler("charm");
        if (handlerOpt.isEmpty()) return;

        var stacks = handlerOpt.get().getStacks();
        for (int i = 0; i < stacks.getSlots(); i++) {
            var stack = stacks.getStackInSlot(i);
            if (stack.is(Moditems.Krakens_Wrath.get())) {
                int s = stack.getOrDefault(ModDataComponents.ATTACK_STACKS.get(), 0);
                totalStacks += s;
                if (s >= 15) fullyStackedCount++;
            }
        }

        if (totalStacks <= 0) return;

        // 3. 攻击力加成：当前攻击力 × 3.5% × 总层数
        if (attackAttr != null) {
            double baseAttack = attackAttr.getValue();   // 此时已移除被动，读到的是基础值
            double bonus = baseAttack * 0.035 * totalStacks;
            if (bonus > 0) {
                attackAttr.addTransientModifier(new AttributeModifier(
                        atkId, bonus, AttributeModifier.Operation.ADD_VALUE
                ));
            }
        }

        // 4. 攻速加成：每个满 15 层的饰品提供 +15%
        if (speedAttr != null && fullyStackedCount > 0) {
            speedAttr.addTransientModifier(new AttributeModifier(
                    spdId, 0.15 * fullyStackedCount, AttributeModifier.Operation.ADD_MULTIPLIED_BASE
            ));
        }
    }

    /** 正义之手：每秒重算动态攻击力加成（血量 >50% 时翻倍） */
    private void onHandOfJusticeTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return;
        if (player.tickCount % 20 != 0) return; // 每秒重算一次

        var attackAttr = player.getAttribute(net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE);
        if (attackAttr == null) return;

        net.minecraft.resources.ResourceLocation passiveId =
                net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(MOD_ID, "hand_of_justice_passive_attack");

        // 1. 先移除旧的被动，避免叠加
        attackAttr.removeModifier(passiveId);

        // 2. 检查佩戴
        int count = countCharmItems(player, Moditems.Hand_Of_Justice.get());
        if (count == 0) return;

        // 3. 血量 > 50% → 攻击力加成翻倍
        boolean highHp = player.getHealth() > player.getMaxHealth() * 0.5f;
        float perItem = highHp ? 0.36f : 0.18f;

        // 4. 读取当前攻击力（被动已移除，读到的是基础值）→ ×比例 ×数量
        double baseAttack = attackAttr.getValue();
        double bonus = baseAttack * perItem * count;

        if (bonus > 0) {
            attackAttr.addTransientModifier(new AttributeModifier(
                    passiveId, bonus, AttributeModifier.Operation.ADD_VALUE
            ));
        }
    }

    private void onDragonsClawTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return;
        if (player.tickCount == 0 || player.tickCount % 40 != 0) return; // 每 2 秒触发一次

        int count = countCharmItems(player, Moditems.Dragons_Claw.get());
        if (count == 0) return;

        // 治疗 2.5% 最大生命值（每个独立叠加）
        float healAmount = player.getMaxHealth() * 0.025f * count;
        if (healAmount > 0) {
            player.heal(healAmount);
        }
    }

    private void onBloodthirsterTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return;
        if (player.tickCount % 10 != 0) return; // 每 0.5 秒检查一次

        int count = countCharmItems(player, Moditems.Bloodthirster.get());
        if (count == 0) return;

        // 检查是否低于 50% 生命值
        float health = player.getHealth();
        float maxHealth = player.getMaxHealth();
        if (health >= maxHealth * 0.5f) return;

        // 检查冷却
        if (player.getCooldowns().isOnCooldown(Moditems.Bloodthirster.get())) return;

        // 获得 30% 最大生命值的伤害吸收（每个独立叠加），持续 5 秒
        float absorptionAmount = maxHealth * 0.30f * count;
        int amplifier = (int) Math.ceil(absorptionAmount / 4.0) - 1;
        if (amplifier < 0) amplifier = 0;
        player.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 100, amplifier, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));

        // 冷却 60 秒（吃冷却缩减），原版冷却自带遮罩
        float reduction = getCooldownReduction(player);
        int actualCooldown = (int) (1200 * (1.0f - reduction));
        player.getCooldowns().addCooldown(Moditems.Bloodthirster.get(), actualCooldown);
    }

    /** 大亨之铠：受伤时每个饰品 +1 层（上限 35） */
    private void onCrownguardDamage(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        if (!(event.getEntity() instanceof Player player)) return;
        if (player.level().isClientSide()) return;

        var curiosOpt = CuriosApi.getCuriosInventory(player);
        if (curiosOpt.isEmpty()) return;
        var handlerOpt = curiosOpt.get().getStacksHandler("charm");
        if (handlerOpt.isEmpty()) return;

        var stacks = handlerOpt.get().getStacks();
        for (int i = 0; i < stacks.getSlots(); i++) {
            var stack = stacks.getStackInSlot(i);
            if (stack.is(Moditems.Crownguard.get())) {
                int current = stack.getOrDefault(ModDataComponents.DEFENSE_STACKS.get(), 0);
                if (current < 35) {
                    stack.set(ModDataComponents.DEFENSE_STACKS.get(), current + 1);
                }
            }
        }
    }

    /** 大亨之铠：每秒重算动态属性；满层每 10 秒给奖励 */
    private void onCrownguardTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return;
        if (player.tickCount % 20 != 0) return; // 每秒重算一次

        var armorAttr = player.getAttribute(net.minecraft.world.entity.ai.attributes.Attributes.ARMOR);
        var toughnessAttr = player.getAttribute(net.minecraft.world.entity.ai.attributes.Attributes.ARMOR_TOUGHNESS);
        var healthAttr = player.getAttribute(net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH);

        net.minecraft.resources.ResourceLocation armorId =
                net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(MOD_ID, "crownguard_passive_armor");
        net.minecraft.resources.ResourceLocation toughId =
                net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(MOD_ID, "crownguard_passive_toughness");
        net.minecraft.resources.ResourceLocation healthId =
                net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(MOD_ID, "crownguard_passive_health");

        // 1. 先移除旧的被动，避免叠加
        if (armorAttr != null) armorAttr.removeModifier(armorId);
        if (toughnessAttr != null) toughnessAttr.removeModifier(toughId);
        if (healthAttr != null) healthAttr.removeModifier(healthId);

        // 2. 遍历所有大亨之铠，累加总层数 + 统计满层个数
        int totalStacks = 0;
        int fullyStackedCount = 0;

        var curiosOpt = CuriosApi.getCuriosInventory(player);
        if (curiosOpt.isEmpty()) return;
        var handlerOpt = curiosOpt.get().getStacksHandler("charm");
        if (handlerOpt.isEmpty()) return;

        var stacks = handlerOpt.get().getStacks();
        for (int i = 0; i < stacks.getSlots(); i++) {
            var stack = stacks.getStackInSlot(i);
            if (stack.is(Moditems.Crownguard.get())) {
                int s = stack.getOrDefault(ModDataComponents.DEFENSE_STACKS.get(), 0);
                totalStacks += s;
                if (s >= 35) fullyStackedCount++;
            }
        }

        // 3. 挂载动态属性（每层 0.5）
        if (totalStacks > 0) {
            double bonus = totalStacks * 0.5;
            if (armorAttr != null) {
                armorAttr.addTransientModifier(new AttributeModifier(armorId, bonus, AttributeModifier.Operation.ADD_VALUE));
            }
            if (toughnessAttr != null) {
                toughnessAttr.addTransientModifier(new AttributeModifier(toughId, bonus, AttributeModifier.Operation.ADD_VALUE));
            }
            if (healthAttr != null) {
                healthAttr.addTransientModifier(new AttributeModifier(healthId, bonus, AttributeModifier.Operation.ADD_VALUE));
            }
        }

        // 4. 满层奖励：每 10 秒（200 tick）发一次
        if (player.tickCount % 200 == 0 && fullyStackedCount > 0) {
            net.minecraft.world.item.Item[] rewards = {
                    net.minecraft.world.item.Items.COAL,
                    net.minecraft.world.item.Items.IRON_INGOT,
                    net.minecraft.world.item.Items.GOLD_INGOT,
                    net.minecraft.world.item.Items.DIAMOND
            };
            for (int i = 0; i < fullyStackedCount; i++) {
                net.minecraft.world.item.Item picked = rewards[player.getRandom().nextInt(rewards.length)];
                player.addItem(new net.minecraft.world.item.ItemStack(picked, 1));
            }
        }
    }

    private void onProtectorsVowTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return;
        if (player.tickCount % 10 != 0) return; // 每 0.5 秒检查一次

        int count = countCharmItems(player, Moditems.Protectors_Vow.get());
        if (count == 0) return;

        // 检查是否低于 40% 生命值
        float health = player.getHealth();
        float maxHealth = player.getMaxHealth();
        if (health >= maxHealth * 0.4f) return;

        // 检查冷却
        if (player.getCooldowns().isOnCooldown(Moditems.Protectors_Vow.get())) return;

        // 1. 恢复 15 点饱食度（每个独立叠加）
        restoreFood(player, 15 * count);

        // 2. 获得 20% 最大生命值的伤害吸收（每个独立叠加）
        float absorptionAmount = maxHealth * 0.20f * count;
        int amplifier = (int) Math.ceil(absorptionAmount / 4.0) - 1;
        if (amplifier < 0) amplifier = 0;
        player.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 100, amplifier, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));

        // 冷却 60 秒（吃冷却缩减），原版冷却自带遮罩
        float reduction = getCooldownReduction(player);
        int actualCooldown = (int) (1200 * (1.0f - reduction));
        player.getCooldowns().addCooldown(Moditems.Protectors_Vow.get(), actualCooldown);
    }

    /** 泰坦的决心：攻击或受伤时每个饰品 +1 层（上限 25） */
    private void onTitansResolveDamage(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        // 找出涉及的玩家（攻击者 或 被攻击者）
        Player involvedPlayer = null;
        var source = event.getSource();
        if (source.getEntity() instanceof Player attacker && attacker != event.getEntity()) {
            involvedPlayer = attacker;      // 玩家作为攻击者
        } else if (event.getEntity() instanceof Player victim) {
            involvedPlayer = victim;        // 玩家作为被攻击者
        }
        if (involvedPlayer == null) return;
        if (involvedPlayer.level().isClientSide()) return;

        var curiosOpt = CuriosApi.getCuriosInventory(involvedPlayer);
        if (curiosOpt.isEmpty()) return;
        var handlerOpt = curiosOpt.get().getStacksHandler("charm");
        if (handlerOpt.isEmpty()) return;

        var stacks = handlerOpt.get().getStacks();
        for (int i = 0; i < stacks.getSlots(); i++) {
            var stack = stacks.getStackInSlot(i);
            if (stack.is(Moditems.Titans_Resolve.get())) {
                int current = stack.getOrDefault(ModDataComponents.RESOLVE_STACKS.get(), 0);
                if (current < 25) {
                    stack.set(ModDataComponents.RESOLVE_STACKS.get(), current + 1);
                }
            }
        }
    }

    /** 泰坦的决心：每秒重算动态攻击力（每层 4% + 满层额外 10%） */
    private void onTitansResolveTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return;
        if (player.tickCount % 20 != 0) return; // 每秒重算一次

        var attackAttr = player.getAttribute(net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE);
        if (attackAttr == null) return;

        net.minecraft.resources.ResourceLocation passiveId =
                net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(MOD_ID, "titans_resolve_passive_attack");

        // 1. 先移除旧的被动，避免叠加
        attackAttr.removeModifier(passiveId);

        // 2. 遍历所有泰坦的决心，累加层数 + 统计满层个数
        int totalStacks = 0;
        int fullyStackedCount = 0;

        var curiosOpt = CuriosApi.getCuriosInventory(player);
        if (curiosOpt.isEmpty()) return;
        var handlerOpt = curiosOpt.get().getStacksHandler("charm");
        if (handlerOpt.isEmpty()) return;

        var stacks = handlerOpt.get().getStacks();
        for (int i = 0; i < stacks.getSlots(); i++) {
            var stack = stacks.getStackInSlot(i);
            if (stack.is(Moditems.Titans_Resolve.get())) {
                int s = stack.getOrDefault(ModDataComponents.RESOLVE_STACKS.get(), 0);
                totalStacks += s;
                if (s >= 25) fullyStackedCount++;
            }
        }

        if (totalStacks <= 0) return;

        // 3. 攻击力加成 = 基础攻击力 × (每层 4% × 总层数 + 满层额外 10% × 满层个数)
        double baseAttack = attackAttr.getValue();
        double bonusRatio = totalStacks * 0.04 + fullyStackedCount * 0.10;
        double bonus = baseAttack * bonusRatio;

        if (bonus > 0) {
            attackAttr.addTransientModifier(new AttributeModifier(
                    passiveId, bonus, AttributeModifier.Operation.ADD_VALUE
            ));
        }
    }

    /** 泰坦的决心：满 25 层时免疫负面效果 */
    private void onTitansResolveImmune(net.neoforged.neoforge.event.entity.living.MobEffectEvent.Applicable event) {
        if (!(event.getEntity() instanceof Player player)) return;
        if (player.level().isClientSide()) return;

        // 只处理负面效果
        if (event.getEffectInstance().getEffect().value().getCategory() != net.minecraft.world.effect.MobEffectCategory.HARMFUL) return;

        // 检查是否有满层的泰坦的决心
        var curiosOpt = CuriosApi.getCuriosInventory(player);
        if (curiosOpt.isEmpty()) return;
        var handlerOpt = curiosOpt.get().getStacksHandler("charm");
        if (handlerOpt.isEmpty()) return;

        var stacks = handlerOpt.get().getStacks();
        for (int i = 0; i < stacks.getSlots(); i++) {
            var stack = stacks.getStackInSlot(i);
            if (stack.is(Moditems.Titans_Resolve.get())) {
                int s = stack.getOrDefault(ModDataComponents.RESOLVE_STACKS.get(), 0);
                if (s >= 25) {
                    // 有任意一个满层 → 免疫
                    event.setResult(net.neoforged.neoforge.event.entity.living.MobEffectEvent.Applicable.Result.DO_NOT_APPLY);
                    return;
                }
            }
        }
    }

    private void onRadiantSpearOfShojinHit(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        var source = event.getSource();
        if (!(source.getEntity() instanceof Player player)) return;
        if (source.getEntity() == event.getEntity()) return;

        int count = countCharmItems(player, Moditems.Radiant_Spear_Of_Shojin.get());
        if (count == 0) return;

        // 每次攻击恢复 10 点饱食度（多个叠加）
        restoreFood(player, 10 * count);
    }

    private void onRadiantGiantSlayerHit(net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent event) {
        var source = event.getSource();
        if (!(source.getEntity() instanceof Player player)) return;
        if (source.getEntity() == event.getEntity()) return;
        if (!(event.getEntity() instanceof net.minecraft.world.entity.LivingEntity target)) return;

        int count = countCharmItems(player, Moditems.Radiant_Giant_Slayer.get());
        if (count == 0) return;

        // 目标最大生命值 > 玩家最大生命值 → 额外 30% 伤害（每个独立叠加）
        if (target.getMaxHealth() > player.getMaxHealth()) {
            event.setAmount(event.getAmount() * (1.0f + 0.30f * count));
        }
    }

    private void onRadiantSteraksGageTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return;
        if (player.tickCount % 10 != 0) return; // 每 0.5 秒检查一次

        int count = countCharmItems(player, Moditems.Radiant_Steraks_Gage.get());
        if (count == 0) return;

        // 检查是否低于 60% 生命值
        float health = player.getHealth();
        float maxHealth = player.getMaxHealth();
        if (health >= maxHealth * 0.6f) return;

        // 检查冷却
        if (player.getCooldowns().isOnCooldown(Moditems.Radiant_Steraks_Gage.get())) return;

        // 获得 80% 最大生命值的伤害吸收（每个独立叠加），持续 6 秒（120 tick）
        float absorptionAmount = maxHealth * 0.80f * count;
        int amplifier = (int) Math.ceil(absorptionAmount / 4.0) - 1;
        if (amplifier < 0) amplifier = 0;
        player.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 120, amplifier, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));

        // 冷却 60 秒（吃冷却缩减），原版冷却自带遮罩
        float reduction = getCooldownReduction(player);
        int actualCooldown = (int) (1200 * (1.0f - reduction));
        player.getCooldowns().addCooldown(Moditems.Radiant_Steraks_Gage.get(), actualCooldown);
    }

    private void onRadiantSteadfastHeartTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return;
        if (player.tickCount % 20 != 0) return; // 每秒检查一次

        int count = countCharmItems(player, Moditems.Radiant_Steadfast_Heart.get());
        if (count == 0) return;

        // 判断血量：≥ 50% → 抗性 II；< 50% → 抗性 I
        boolean highHp = player.getHealth() >= player.getMaxHealth() * 0.5f;
        int amplifier = highHp ? 1 : 0;

        // 持续 40 tick（2 秒）→ 每 20 tick 刷新一次，中间不断档
        player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, amplifier, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));
    }

    /** 辉耀海怪之怒：攻击命中 → 每个饰品 +1 层（上限 15） */
    private void onRadiantKrakensWrathHit(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        var source = event.getSource();
        if (!(source.getEntity() instanceof Player player)) return;
        if (source.getEntity() == event.getEntity()) return;

        var curiosOpt = CuriosApi.getCuriosInventory(player);
        if (curiosOpt.isEmpty()) return;
        var handlerOpt = curiosOpt.get().getStacksHandler("charm");
        if (handlerOpt.isEmpty()) return;

        var stacks = handlerOpt.get().getStacks();
        for (int i = 0; i < stacks.getSlots(); i++) {
            var stack = stacks.getStackInSlot(i);
            if (stack.is(Moditems.Radiant_Krakens_Wrath.get())) {
                int current = stack.getOrDefault(ModDataComponents.ATTACK_STACKS.get(), 0);
                if (current < 15) {
                    stack.set(ModDataComponents.ATTACK_STACKS.get(), current + 1);
                }
            }
        }
    }

    /** 辉耀海怪之怒：每秒重算动态属性（每层 7% 攻击力，满层 +30% 攻速） */
    private void onRadiantKrakensWrathTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return;
        if (player.tickCount % 20 != 0) return; // 每秒重算一次

        var attackAttr = player.getAttribute(net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE);
        var speedAttr = player.getAttribute(net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_SPEED);

        net.minecraft.resources.ResourceLocation atkId =
                net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(MOD_ID, "radiant_krakens_wrath_passive_attack");
        net.minecraft.resources.ResourceLocation spdId =
                net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(MOD_ID, "radiant_krakens_wrath_passive_speed");

        // 1. 先移除旧的被动，避免叠加
        if (attackAttr != null) attackAttr.removeModifier(atkId);
        if (speedAttr != null) speedAttr.removeModifier(spdId);

        // 2. 遍历所有辉耀海怪之怒，累加层数 + 统计满层个数
        int totalStacks = 0;
        int fullyStackedCount = 0;

        var curiosOpt = CuriosApi.getCuriosInventory(player);
        if (curiosOpt.isEmpty()) return;
        var handlerOpt = curiosOpt.get().getStacksHandler("charm");
        if (handlerOpt.isEmpty()) return;

        var stacks = handlerOpt.get().getStacks();
        for (int i = 0; i < stacks.getSlots(); i++) {
            var stack = stacks.getStackInSlot(i);
            if (stack.is(Moditems.Radiant_Krakens_Wrath.get())) {
                int s = stack.getOrDefault(ModDataComponents.ATTACK_STACKS.get(), 0);
                totalStacks += s;
                if (s >= 15) fullyStackedCount++;
            }
        }

        if (totalStacks <= 0) return;

        // 3. 攻击力加成：当前攻击力 × 7% × 总层数
        if (attackAttr != null) {
            double baseAttack = attackAttr.getValue();
            double bonus = baseAttack * 0.07 * totalStacks;
            if (bonus > 0) {
                attackAttr.addTransientModifier(new AttributeModifier(
                        atkId, bonus, AttributeModifier.Operation.ADD_VALUE
                ));
            }
        }

        // 4. 攻速加成：每个满 15 层的饰品提供 +30%
        if (speedAttr != null && fullyStackedCount > 0) {
            speedAttr.addTransientModifier(new AttributeModifier(
                    spdId, 0.30 * fullyStackedCount, AttributeModifier.Operation.ADD_MULTIPLIED_BASE
            ));
        }
    }

    /** 辉耀正义之手：每秒重算动态攻击力加成（血量 >50% 时翻倍） */
    private void onRadiantHandOfJusticeTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return;
        if (player.tickCount % 20 != 0) return; // 每秒重算一次

        var attackAttr = player.getAttribute(net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE);
        if (attackAttr == null) return;

        net.minecraft.resources.ResourceLocation passiveId =
                net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(MOD_ID, "radiant_hand_of_justice_passive_attack");

        // 1. 先移除旧的被动，避免叠加
        attackAttr.removeModifier(passiveId);

        // 2. 检查佩戴
        int count = countCharmItems(player, Moditems.Radiant_Hand_Of_Justice.get());
        if (count == 0) return;

        // 3. 血量 > 50% → 攻击力加成翻倍
        boolean highHp = player.getHealth() > player.getMaxHealth() * 0.5f;
        float perItem = highHp ? 0.70f : 0.35f;

        // 4. 读取当前攻击力（被动已移除，读到的是基础值）→ ×比例 ×数量
        double baseAttack = attackAttr.getValue();
        double bonus = baseAttack * perItem * count;

        if (bonus > 0) {
            attackAttr.addTransientModifier(new AttributeModifier(
                    passiveId, bonus, AttributeModifier.Operation.ADD_VALUE
            ));
        }
    }

    private void onRadiantDragonsClawTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return;
        if (player.tickCount == 0 || player.tickCount % 40 != 0) return; // 每 2 秒触发一次

        int count = countCharmItems(player, Moditems.Radiant_Dragons_Claw.get());
        if (count == 0) return;

        // 治疗 5% 最大生命值（每个独立叠加）
        float healAmount = player.getMaxHealth() * 0.05f * count;
        if (healAmount > 0) {
            player.heal(healAmount);
        }
    }

    private void onRadiantBloodthirsterTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return;
        if (player.tickCount % 10 != 0) return; // 每 0.5 秒检查一次

        int count = countCharmItems(player, Moditems.Radiant_Bloodthirster.get());
        if (count == 0) return;

        // 检查是否低于 40% 生命值
        float health = player.getHealth();
        float maxHealth = player.getMaxHealth();
        if (health >= maxHealth * 0.4f) return;

        // 检查冷却
        if (player.getCooldowns().isOnCooldown(Moditems.Radiant_Bloodthirster.get())) return;

        // 获得 50% 最大生命值的伤害吸收（每个独立叠加），持续 5 秒
        float absorptionAmount = maxHealth * 0.50f * count;
        int amplifier = (int) Math.ceil(absorptionAmount / 4.0) - 1;
        if (amplifier < 0) amplifier = 0;
        player.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 100, amplifier, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));

        // 冷却 60 秒（吃冷却缩减），原版冷却自带遮罩
        float reduction = getCooldownReduction(player);
        int actualCooldown = (int) (1200 * (1.0f - reduction));
        player.getCooldowns().addCooldown(Moditems.Radiant_Bloodthirster.get(), actualCooldown);
    }

    private void onRadiantProtectorsVowTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return;
        if (player.tickCount % 10 != 0) return; // 每 0.5 秒检查一次

        int count = countCharmItems(player, Moditems.Radiant_Protectors_Vow.get());
        if (count == 0) return;

        // 检查是否低于 40% 生命值
        float health = player.getHealth();
        float maxHealth = player.getMaxHealth();
        if (health >= maxHealth * 0.4f) return;

        // 检查冷却
        if (player.getCooldowns().isOnCooldown(Moditems.Radiant_Protectors_Vow.get())) return;

        // 1. 恢复 30 点饱食度（每个独立叠加）
        restoreFood(player, 30 * count);

        // 2. 获得 50% 最大生命值的伤害吸收（每个独立叠加），持续 5 秒（100 tick）
        float absorptionAmount = maxHealth * 0.50f * count;
        int amplifier = (int) Math.ceil(absorptionAmount / 4.0) - 1;
        if (amplifier < 0) amplifier = 0;
        player.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 100, amplifier, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));

        // 冷却 60 秒（吃冷却缩减），原版冷却自带遮罩
        float reduction = getCooldownReduction(player);
        int actualCooldown = (int) (1200 * (1.0f - reduction));
        player.getCooldowns().addCooldown(Moditems.Radiant_Protectors_Vow.get(), actualCooldown);
    }

    /** 辉耀泰坦的决心：攻击或受伤时每个饰品 +1 层（上限 25） */
    private void onRadiantTitansResolveDamage(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        // 找出涉及的玩家（攻击者 或 被攻击者）
        Player involvedPlayer = null;
        var source = event.getSource();
        if (source.getEntity() instanceof Player attacker && attacker != event.getEntity()) {
            involvedPlayer = attacker;      // 玩家作为攻击者
        } else if (event.getEntity() instanceof Player victim) {
            involvedPlayer = victim;        // 玩家作为被攻击者
        }
        if (involvedPlayer == null) return;
        if (involvedPlayer.level().isClientSide()) return;

        var curiosOpt = CuriosApi.getCuriosInventory(involvedPlayer);
        if (curiosOpt.isEmpty()) return;
        var handlerOpt = curiosOpt.get().getStacksHandler("charm");
        if (handlerOpt.isEmpty()) return;

        var stacks = handlerOpt.get().getStacks();
        for (int i = 0; i < stacks.getSlots(); i++) {
            var stack = stacks.getStackInSlot(i);
            if (stack.is(Moditems.Radiant_Titans_Resolve.get())) {
                int current = stack.getOrDefault(ModDataComponents.RESOLVE_STACKS.get(), 0);
                if (current < 25) {
                    stack.set(ModDataComponents.RESOLVE_STACKS.get(), current + 1);
                }
            }
        }
    }

    /** 辉耀泰坦的决心：每秒重算动态攻击力（每层 8% + 满层额外 20%） */
    private void onRadiantTitansResolveTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return;
        if (player.tickCount % 20 != 0) return; // 每秒重算一次

        var attackAttr = player.getAttribute(net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE);
        if (attackAttr == null) return;

        net.minecraft.resources.ResourceLocation passiveId =
                net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(MOD_ID, "radiant_titans_resolve_passive_attack");

        // 1. 先移除旧的被动，避免叠加
        attackAttr.removeModifier(passiveId);

        // 2. 遍历所有辉耀泰坦的决心，累加层数 + 统计满层个数
        int totalStacks = 0;
        int fullyStackedCount = 0;

        var curiosOpt = CuriosApi.getCuriosInventory(player);
        if (curiosOpt.isEmpty()) return;
        var handlerOpt = curiosOpt.get().getStacksHandler("charm");
        if (handlerOpt.isEmpty()) return;

        var stacks = handlerOpt.get().getStacks();
        for (int i = 0; i < stacks.getSlots(); i++) {
            var stack = stacks.getStackInSlot(i);
            if (stack.is(Moditems.Radiant_Titans_Resolve.get())) {
                int s = stack.getOrDefault(ModDataComponents.RESOLVE_STACKS.get(), 0);
                totalStacks += s;
                if (s >= 25) fullyStackedCount++;
            }
        }

        if (totalStacks <= 0) return;

        // 3. 攻击力加成 = 基础攻击力 × (每层 8% × 总层数 + 满层额外 20% × 满层个数)
        double baseAttack = attackAttr.getValue();
        double bonusRatio = totalStacks * 0.08 + fullyStackedCount * 0.20;
        double bonus = baseAttack * bonusRatio;

        if (bonus > 0) {
            attackAttr.addTransientModifier(new AttributeModifier(
                    passiveId, bonus, AttributeModifier.Operation.ADD_VALUE
            ));
        }
    }

    /** 辉耀泰坦的决心：满 25 层时免疫负面效果 */
    private void onRadiantTitansResolveImmune(net.neoforged.neoforge.event.entity.living.MobEffectEvent.Applicable event) {
        if (!(event.getEntity() instanceof Player player)) return;
        if (player.level().isClientSide()) return;

        // 只处理负面效果
        if (event.getEffectInstance().getEffect().value().getCategory() != net.minecraft.world.effect.MobEffectCategory.HARMFUL) return;

        // 检查是否有满层的辉耀泰坦的决心
        var curiosOpt = CuriosApi.getCuriosInventory(player);
        if (curiosOpt.isEmpty()) return;
        var handlerOpt = curiosOpt.get().getStacksHandler("charm");
        if (handlerOpt.isEmpty()) return;

        var stacks = handlerOpt.get().getStacks();
        for (int i = 0; i < stacks.getSlots(); i++) {
            var stack = stacks.getStackInSlot(i);
            if (stack.is(Moditems.Radiant_Titans_Resolve.get())) {
                int s = stack.getOrDefault(ModDataComponents.RESOLVE_STACKS.get(), 0);
                if (s >= 25) {
                    // 有任意一个满层 → 免疫
                    event.setResult(net.neoforged.neoforge.event.entity.living.MobEffectEvent.Applicable.Result.DO_NOT_APPLY);
                    return;
                }
            }
        }
    }

    private void onVictoryRushHit(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        var source = event.getSource();
        if (!(source.getEntity() instanceof Player player)) return;
        if (!(source.getDirectEntity() instanceof Player)) return; // 必须是玩家直接物理攻击，防止溅射递归
        if (source.getEntity() == event.getEntity()) return;
        if (!(event.getEntity() instanceof net.minecraft.world.entity.LivingEntity target)) return;

        // 防止 AOE 造成伤害时再次叠层触发无限循环
        if (player.getPersistentData().getBoolean("victory_rush_triggering")) return;

        var curiosOpt = CuriosApi.getCuriosInventory(player);
        if (curiosOpt.isEmpty()) return;
        var handlerOpt = curiosOpt.get().getStacksHandler("charm");
        if (handlerOpt.isEmpty()) return;

        var stacks = handlerOpt.get().getStacks();
        for (int i = 0; i < stacks.getSlots(); i++) {
            var stack = stacks.getStackInSlot(i);
            if (stack.is(Moditems.Victory_Rush.get())) {
                int current = stack.getOrDefault(ModDataComponents.VICTORY_STACKS.get(), 0);

                // 叠层
                current++;

                if (current >= 3) {
                    // 触发 AOE
                    player.getPersistentData().putBoolean("victory_rush_triggering", true);

                    // 140% 攻击力伤害（走护甲）
                    float damage = (float) (player.getAttributeValue(net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE) * 1.4f);

                    // 主目标火焰粒子
                    if (target.level() instanceof ServerLevel serverLevel) {
                        serverLevel.sendParticles(
                                net.minecraft.core.particles.ParticleTypes.FLAME,
                                target.getX(), target.getY() + 1.0, target.getZ(),
                                30, 0.5, 0.5, 0.5, 0.05
                        );
                    }

                    // 获取周围半径 2 格的生物（排除玩家）
                    var nearbyEntities = target.level().getEntitiesOfClass(
                            net.minecraft.world.entity.LivingEntity.class,
                            target.getBoundingBox().inflate(2.0),
                            e -> e.isAlive() && !(e instanceof Player) && !isTamed(e)
                    );

                    // 主目标也可能在里面，一起处理
                    for (var entity : nearbyEntities) {
                        entity.invulnerableTime = 0;
                        // 使用 playerAttack 使伤害吃护甲，并且算作玩家击杀
                        hurtThroughArmor(entity, damage, player);
                    }

                    // 消耗所有层数
                    current = 0;
                    player.getPersistentData().putBoolean("victory_rush_triggering", false);
                }

                // 保存层数
                stack.set(ModDataComponents.VICTORY_STACKS.get(), current);
            }
        }
    }

    private void onTimeDistortionHit(net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent event) {
        var source = event.getSource();
        if (!(source.getEntity() instanceof Player player)) return;
        if (source.getEntity() == event.getEntity()) return;
        if (!(event.getEntity() instanceof net.minecraft.world.entity.LivingEntity target)) return;
        if (target.isDeadOrDying()) return;

        int count = countCharmItems(player, Moditems.Time_Distortion.get());
        if (count == 0) return;

        // 1. 先立刻挂上 15 秒（300 tick）失重效果
        target.addEffect(new MobEffectInstance(ModEffects.WEIGHTLESS, 300, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));

        // 2. 再判断目标是否处于“降速”状态（原版缓慢 或 失重）
        if (target.hasEffect(MobEffects.MOVEMENT_SLOWDOWN) || target.hasEffect(ModEffects.WEIGHTLESS)) {
            // 额外造成 100% 攻击力伤害（走护甲计算）
            float bonusDamage = (float) (player.getAttributeValue(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE) * 1.00f * count);

            event.setAmount(event.getAmount() + bonusDamage);
        }
    }

    private void onGentleButCruelHit(net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent event) {
        var source = event.getSource();
        if (!(source.getEntity() instanceof Player player)) return;
        if (source.getEntity() == event.getEntity()) return;
        if (!(event.getEntity() instanceof net.minecraft.world.entity.LivingEntity target)) return;
        if (target.isDeadOrDying()) return;

        int count = countCharmItems(player, Moditems.Gentle_But_Cruel.get());
        if (count == 0) return;

        // 5 秒冷却（吃冷却缩减，用原版冷却显示遮罩）
        if (player.getCooldowns().isOnCooldown(Moditems.Gentle_But_Cruel.get())) return;
        float reduction = getCooldownReduction(player);
        int actualCooldown = (int) (100 * (1.0f - reduction));
        player.getCooldowns().addCooldown(Moditems.Gentle_But_Cruel.get(), actualCooldown);

        // 1. 额外造成 140% 攻击力伤害（直接加到本次伤害上，统一走护甲计算）
        float bonusDamage = (float) (player.getAttributeValue(net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE) * 1.40f * count);
        event.setAmount(event.getAmount() + bonusDamage);

        // 2. 施加感电（Shock）效果，持续 10 秒（200 tick），1级（amplifier 0）
        target.addEffect(new MobEffectInstance(ModEffects.SHOCK, 200, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));
    }

    private void onAwaitingSystemResponseHit(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        var source = event.getSource();
        if (!(source.getEntity() instanceof Player player)) return;
        if (source.getEntity() == event.getEntity()) return;
        if (!(event.getEntity() instanceof net.minecraft.world.entity.LivingEntity target)) return;
        if (target.isDeadOrDying()) return;

        int count = countCharmItems(player, Moditems.Awaiting_System_Response.get());
        if (count == 0) return;

        // 随机挑选 1 个缺陷（直接取 DeferredHolder，它本质上是 Holder，不用 .get()）
        int randomIndex = player.getRandom().nextInt(3);
        var randomBug = switch (randomIndex) {
            case 0 -> ModEffects.BUG_ATK;
            case 1 -> ModEffects.BUG_DEF;
            default -> ModEffects.BUG_SPD;
        };

        // 施加持续 15 秒（300 tick）的缺陷
        target.addEffect(new MobEffectInstance(randomBug, 300, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));
    }

    private void onLeadingTheWayHit(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        var source = event.getSource();
        if (!(source.getEntity() instanceof Player player)) return;
        if (source.getEntity() == event.getEntity()) return;

        int count = countCharmItems(player, Moditems.Leading_The_Way.get());
        if (count == 0) return;

        // 记录 buff 结束时间到 10 秒（200 tick）
        long currentTime = player.level().getGameTime();
        player.getPersistentData().putLong("leading_the_way_buff_end", currentTime + 200);

        // 移速 +30%
        var speedAttr = player.getAttribute(net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED);
        if (speedAttr != null) {
            net.minecraft.resources.ResourceLocation id = net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(MOD_ID, "leading_the_way_speed");
            speedAttr.removeModifier(id);
            speedAttr.addTransientModifier(new AttributeModifier(id, 0.30 * count, AttributeModifier.Operation.ADD_MULTIPLIED_BASE));
        }
    }

    private void onLeadingTheWayTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return;

        long currentTime = player.level().getGameTime();
        long buffEnd = player.getPersistentData().getLong("leading_the_way_buff_end");

        // buff 未过期 → 什么都不做
        if (currentTime < buffEnd) return;

        // buff 已过期 → 移除移速修饰符
        var speedAttr = player.getAttribute(net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED);
        if (speedAttr != null) {
            speedAttr.removeModifier(net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(MOD_ID, "leading_the_way_speed"));
        }
    }

    private void onResurgenceKill(net.neoforged.neoforge.event.entity.living.LivingDeathEvent event) {
        // 获取击杀者
        if (!(event.getEntity().getKillCredit() instanceof Player player)) return;
        if (player.level().isClientSide()) return;

        int count = countCharmItems(player, Moditems.Resurgence.get());
        if (count == 0) return;

        // 如果当前已经拥有增幅效果，则不再获得（不刷新持续时间）
        if (player.hasEffect(ModEffects.AMPLIFICATION)) return;

        // 施加 15 秒（300 tick）的增幅效果
        // 注意这里使用的是 DeferredHolder，不用 .get()
        player.addEffect(new MobEffectInstance(ModEffects.AMPLIFICATION, 300, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));
    }

    private void onUnyieldingWillRevive(net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent event) {
        if (!(event.getEntity() instanceof Player player)) return;
        if (player.level().isClientSide()) return;

        // 检查是否致死
        if (player.getHealth() - event.getAmount() > 0) return;

        int count = countCharmItems(player, Moditems.Unyielding_Will.get());
        if (count == 0) return;

        // 检查冷却（120 秒 = 2400 tick，吃 CDR）
        if (player.getCooldowns().isOnCooldown(Moditems.Unyielding_Will.get())) return;

        // 取消伤害
        event.setCanceled(true);

        // 回复 50% 最大生命值
        player.setHealth(player.getMaxHealth() * 0.5f);

        // 添加冷却遮罩
        float reduction = getCooldownReduction(player);
        int actualCooldown = (int) (2400 * (1.0f - reduction));
        player.getCooldowns().addCooldown(Moditems.Unyielding_Will.get(), actualCooldown);

        // 播放音效（图腾音效，无动画）
        player.level().playSound(null, player.getX(), player.getY(), player.getZ(),
                SoundEvents.TOTEM_USE, SoundSource.PLAYERS, 1.0F, 1.0F);

        // 粒子效果
        if (player.level() instanceof ServerLevel serverLevel) {
            // 蓝白粒子
            serverLevel.sendParticles(
                    new DustParticleOptions(new Vector3f(0.0f, 0.5f, 1.0f), 1.0f),
                    player.getX(), player.getY() + 1.0, player.getZ(),
                    60, 0.5, 0.5, 0.5, 0.05
            );
            serverLevel.sendParticles(
                    new DustParticleOptions(new Vector3f(1.0f, 1.0f, 1.0f), 0.8f),
                    player.getX(), player.getY() + 1.0, player.getZ(),
                    40, 0.4, 0.4, 0.4, 0.02
            );
            // 雪花粒子
            serverLevel.sendParticles(
                    net.minecraft.core.particles.ParticleTypes.SNOWFLAKE,
                    player.getX(), player.getY() + 1.0, player.getZ(),
                    40, 0.5, 0.5, 0.5, 0.05
            );
        }
    }

    /** 因为我们是家人：受到的伤害降低 10% */
    private void onBecauseWereFamilyReduceDamage(net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent event) {
        if (!(event.getEntity() instanceof Player player)) return;
        if (player.level().isClientSide()) return;

        int count = countCharmItems(player, Moditems.Because_Were_Family.get());
        if (count == 0) return;

        // 每个降低 10%，用 Math.max 防止减伤超过 100%
        float reduction = Math.min(0.10f * count, 1.0f);
        event.setAmount(event.getAmount() * (1.0f - reduction));
    }

    /** 因为我们是家人：受到生物攻击时反击 */
    private void onBecauseWereFamilyCounter(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        if (!(event.getEntity() instanceof Player player)) return;
        if (player.level().isClientSide()) return;

        int count = countCharmItems(player, Moditems.Because_Were_Family.get());
        if (count == 0) return;

        var source = event.getSource();
        // 必须是生物攻击，且不能是自己（防止自杀/反弹死循环）
        if (!(source.getEntity() instanceof net.minecraft.world.entity.LivingEntity attacker)) return;
        if (attacker == player) return;

        // 160% 攻击力伤害（通过 playerAttack 走护甲计算，且能触发玩家的吸血等特效）
        float counterDamage = (float) (player.getAttributeValue(
                net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE) * 1.60f * count);

        if (counterDamage > 0) {
            // 播放铁傀儡受伤音效
            player.level().playSound(null, player.getX(), player.getY(), player.getZ(),
                    SoundEvents.IRON_GOLEM_HURT, SoundSource.PLAYERS, 1.0F, 1.0F);

            // 对攻击者造成伤害
            attacker.invulnerableTime = 0; // 清空无敌帧保证反击必定生效
            hurtThroughArmor(attacker, counterDamage, player);
        }
    }

    /** 猪市？！：攻击时召唤“账账”并下达攻击指令 */
    private void onTrotterMarketHit(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        var source = event.getSource();
        if (!(source.getEntity() instanceof Player player)) return;
        if (source.getEntity() == event.getEntity()) return;
        if (!(event.getEntity() instanceof net.minecraft.world.entity.LivingEntity target)) return;
        if (target.isDeadOrDying()) return;

        int count = countCharmItems(player, Moditems.Trotter_Market.get());
        if (count == 0) return;

        // 找猪
        var pigs = player.level().getEntitiesOfClass(net.minecraft.world.entity.animal.Pig.class,
                player.getBoundingBox().inflate(100.0),
                p -> p.getPersistentData().getBoolean("is_trotter_market_pig")
                        && p.getPersistentData().hasUUID("trotter_market_owner")
                        && p.getPersistentData().getUUID("trotter_market_owner").equals(player.getUUID())
                        && p.isAlive());

        net.minecraft.world.entity.animal.Pig pig = pigs.isEmpty() ? null : pigs.get(0);

        if (pig == null) {
            // 召唤新的账账
            pig = net.minecraft.world.entity.EntityType.PIG.create(player.level());
            if (pig != null) {
                pig.setCustomName(Component.translatable("entity.chimera.trotter_market.pig_name"));
                pig.setCustomNameVisible(true);
                pig.setInvulnerable(true);
                pig.moveTo(player.getX(), player.getY(), player.getZ(), player.getYRot(), 0.0F);
                pig.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, -1, 3, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));

                pig.getPersistentData().putBoolean("is_trotter_market_pig", true);
                pig.getPersistentData().putUUID("trotter_market_owner", player.getUUID());

                player.level().addFreshEntity(pig);
            }
        }

        // 给账账下达“攻击这个目标”的指令
        if (pig != null) {
            pig.getPersistentData().putUUID("trotter_market_target", target.getUUID());
            pig.getPersistentData().putDouble("trotter_market_damage", player.getAttributeValue(net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE) * 1.50f * count);
        }
    }

    /** 猪市？！：账账的传送、Buff维护及冲锋攻击逻辑 */
    private void onTrotterMarketTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return;
        if (player.tickCount % 10 != 0) return; // 每 0.5 秒检查一次

        int count = countCharmItems(player, Moditems.Trotter_Market.get());
        if (count == 0) return;

        var pigs = player.level().getEntitiesOfClass(net.minecraft.world.entity.animal.Pig.class,
                player.getBoundingBox().inflate(100.0),
                p -> p.getPersistentData().getBoolean("is_trotter_market_pig")
                        && p.getPersistentData().hasUUID("trotter_market_owner")
                        && p.getPersistentData().getUUID("trotter_market_owner").equals(player.getUUID())
                        && p.isAlive());

        for (var pig : pigs) {
            // 传送与 Buff 逻辑
            if (pig.distanceTo(player) > 10.0 && !pig.getPersistentData().hasUUID("trotter_market_target")) {
                pig.moveTo(player.getX(), player.getY(), player.getZ(), player.getYRot(), 0.0F);
                if (pig.level() instanceof ServerLevel serverLevel) {
                    serverLevel.sendParticles(net.minecraft.core.particles.ParticleTypes.CLOUD,
                            pig.getX(), pig.getY() + 0.5, pig.getZ(), 10, 0.2, 0.2, 0.2, 0.05);
                }
            }

            if (!pig.hasEffect(MobEffects.MOVEMENT_SPEED) || pig.getEffect(MobEffects.MOVEMENT_SPEED).getDuration() < 20) {
                pig.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, -1, 3, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));
            }

            // 冲锋攻击逻辑
            if (pig.getPersistentData().hasUUID("trotter_market_target")) {
                java.util.UUID targetUUID = pig.getPersistentData().getUUID("trotter_market_target");
                net.minecraft.world.entity.LivingEntity target = null;

                // 在附近寻找目标
                for (var entity : pig.level().getEntitiesOfClass(net.minecraft.world.entity.LivingEntity.class, pig.getBoundingBox().inflate(20.0))) {
                    if (entity.getUUID().equals(targetUUID)) {
                        target = entity;
                        break;
                    }
                }

                if (target != null && target.isAlive()) {
                    // 让猪冲向目标
                    pig.getNavigation().moveTo(target, 1.5); // 1.5 为极速
                    pig.getLookControl().setLookAt(target, 30.0F, 30.0F);

                    // 如果距离够近，触发撕咬！
                    if (pig.distanceTo(target) <= 2.0) {
                        float damage = (float) pig.getPersistentData().getDouble("trotter_market_damage");
                        target.invulnerableTime = 0;
                        // 伤害走 playerAttack，算作玩家的击杀和吸血
                        hurtThroughArmor(target, damage, player);

                        // 播放猪的叫声
                        pig.level().playSound(null, pig.getX(), pig.getY(), pig.getZ(),
                                SoundEvents.PIG_AMBIENT, SoundSource.NEUTRAL, 1.0F, 1.0F);

                        // 攻击完毕，清除目标
                        pig.getPersistentData().remove("trotter_market_target");
                    }
                } else {
                    // 目标死了或不在了，放弃追踪
                    pig.getPersistentData().remove("trotter_market_target");
                }
            }
        }
    }

    /** 猪市？！：蹲下右键收回账账 */
    private void onTrotterMarketRightClick(net.neoforged.neoforge.event.entity.player.PlayerInteractEvent.EntityInteract event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return;

        // 必须蹲下才触发
        if (!player.isShiftKeyDown()) return;

        // 必须是猪
        if (!(event.getTarget() instanceof net.minecraft.world.entity.animal.Pig pig)) return;

        // 必须是账账，且属于当前玩家
        if (!pig.getPersistentData().getBoolean("is_trotter_market_pig")) return;
        if (!pig.getPersistentData().hasUUID("trotter_market_owner")) return;
        if (!pig.getPersistentData().getUUID("trotter_market_owner").equals(player.getUUID())) return;

        // 收回账账：直接移除
        pig.discard(); // 直接从世界中移除

        // 播放收回特效（白烟和音效）
        if (player.level() instanceof ServerLevel serverLevel) {
            serverLevel.sendParticles(net.minecraft.core.particles.ParticleTypes.CLOUD,
                    pig.getX(), pig.getY() + 0.5, pig.getZ(), 15, 0.3, 0.3, 0.3, 0.05);
            serverLevel.playSound(null, pig.getX(), pig.getY(), pig.getZ(),
                    SoundEvents.PIG_DEATH, SoundSource.PLAYERS, 0.8F, 1.5F); // 稍微改个音调，听起来像被吸走
        }

        // 取消原版互动（防止玩家蹲下右键给猪上鞍等）
        event.setCanceled(true);
    }

    /** 生息的轮转：叠层、种花、回血 */
    private void onCycleOfLifeHit(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        var source = event.getSource();
        if (!(source.getEntity() instanceof Player player)) return;
        if (source.getEntity() == event.getEntity()) return;
        if (player.level().isClientSide()) return;

        int count = countCharmItems(player, Moditems.Cycle_Of_Life.get());
        if (count == 0) return;

        // 1. 如果有白花之刻，攻击回复生命
        if (player.hasEffect(ModEffects.ABYSS_FLOWER)) {
            float healAmount = (float) (player.getAttributeValue(net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE) * 0.18f + 24.0f);
            player.heal(healAmount);

            // 客户端心跳粒子
            if (player.level() instanceof ServerLevel sl) {
                sl.sendParticles(net.minecraft.core.particles.ParticleTypes.HEART,
                        player.getX(), player.getY() + 1, player.getZ(), 1, 0.5, 0.5, 0.5, 0.1);
            }
        }

        // 2. 检查冷却（冷却期间不叠层）
        if (player.getCooldowns().isOnCooldown(Moditems.Cycle_Of_Life.get())) return;

        var curiosOpt = CuriosApi.getCuriosInventory(player);
        if (curiosOpt.isEmpty()) return;
        var handlerOpt = curiosOpt.get().getStacksHandler("charm");
        if (handlerOpt.isEmpty()) return;

        var stacks = handlerOpt.get().getStacks();
        for (int i = 0; i < stacks.getSlots(); i++) {
            var stack = stacks.getStackInSlot(i);
            if (stack.is(Moditems.Cycle_Of_Life.get())) {
                int current = stack.getOrDefault(ModDataComponents.FLOWER_STACKS.get(), 0);
                current++;

                if (current >= 2) {
                    current = 0;
                    triggerCycleOfLifeField(player);
                }
                stack.set(ModDataComponents.FLOWER_STACKS.get(), current);
            }
        }
    }

    /** 触发生息的轮转结界 */
    private void triggerCycleOfLifeField(Player player) {
        // 冷却 10 秒（200 tick）
        float reduction = getCooldownReduction(player);
        int actualCooldown = (int) (200 * (1.0f - reduction));
        player.getCooldowns().addCooldown(Moditems.Cycle_Of_Life.get(), actualCooldown);

        // 获得 10 秒白花之刻
        player.addEffect(new MobEffectInstance(ModEffects.ABYSS_FLOWER, 200, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));

        if (player.level() instanceof ServerLevel serverLevel) {
            // 绿色和白色粒子
            serverLevel.sendParticles(new DustParticleOptions(new Vector3f(0.2f, 0.8f, 0.2f), 1.5f),
                    player.getX(), player.getY() + 1, player.getZ(), 50, 1.0, 1.0, 1.0, 0.05);
            serverLevel.sendParticles(new DustParticleOptions(new Vector3f(1f, 1f, 1f), 1.5f),
                    player.getX(), player.getY() + 1, player.getZ(), 50, 1.0, 1.0, 1.0, 0.05);

            // 播放催生音效
            serverLevel.playSound(null, player.getX(), player.getY(), player.getZ(),
                    SoundEvents.BONE_MEAL_USE, SoundSource.PLAYERS, 1.0F, 1.0F);

            // 3x3 区域找泥土种花
            var center = player.blockPosition();
            for (int x = -1; x <= 1; x++) {
                for (int z = -1; z <= 1; z++) {
                    for (int y = -1; y <= 1; y++) {
                        var pos = center.offset(x, y, z);
                        var state = serverLevel.getBlockState(pos);
                        if (state.is(net.minecraft.tags.BlockTags.DIRT)) { // 支持泥土、草方块、砂土等
                            var abovePos = pos.above();
                            if (serverLevel.isEmptyBlock(abovePos)) {
                                serverLevel.setBlockAndUpdate(abovePos, net.minecraft.world.level.block.Blocks.OXEYE_DAISY.defaultBlockState());
                            }
                        }
                    }
                }
            }
        }
    }

    /** 斩勘神形：攻击叠层 */
    private void onPranaExtirpatedHit(net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent event) {
        var source = event.getSource();
        if (!(source.getEntity() instanceof Player player)) return;
        if (source.getEntity() == event.getEntity()) return;
        if (!(event.getEntity() instanceof net.minecraft.world.entity.LivingEntity target)) return;
        if (target.isDeadOrDying()) return;

        int count = countCharmItems(player, Moditems.Prana_Extirpated.get());
        if (count == 0) return;

        // 💡 核心修复 1：如果目标正在被雷劈，禁止叠层
        if (target.getPersistentData().getBoolean("prana_striking")) return;

        MobEffectInstance existing = target.getEffect(ModEffects.LIGHTNING_LORD);
        int currentLevel = existing == null ? 0 : existing.getAmplifier() + 1;
        int newLevel = Math.min(currentLevel + 1, 10);

        if (newLevel >= 10) {
            // 💡 核心修复 2：必须先移除效果，再去劈雷，防止死循环
            target.removeEffect(ModEffects.LIGHTNING_LORD);

            // 满级触发 10 道雷击
            strikeLightning(target, player, 10, count);
        } else {
            // 继续叠层，持续 10 秒（200 tick）
            target.addEffect(new MobEffectInstance(ModEffects.LIGHTNING_LORD, 200, newLevel - 1, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));
            // 记录施法者/件数/层数/预计到期时刻（用来区分"饰品叠出来的"和"指令给的"）
            target.getPersistentData().putUUID("prana_owner", player.getUUID());
            target.getPersistentData().putInt("prana_count", count);
            target.getPersistentData().putInt("prana_level", newLevel);
            target.getPersistentData().putLong("prana_expire_at", target.level().getGameTime() + 200);
        }
    }

    /** 斩勘神形：效果自然结束触发 */
    private void onPranaExtirpatedExpired(net.neoforged.neoforge.event.entity.living.MobEffectEvent.Expired event) {
        // 必须比较 .value()（真实效果对象），不能用 != 比较 holder 引用：
        // 指令赋予时拿到的是注册表 Holder.Reference，饰品赋予时是 DeferredHolder，两者不是同一对象
        if (event.getEffectInstance().getEffect().value() != ModEffects.LIGHTNING_LORD.value()) return;
        if (!(event.getEntity() instanceof net.minecraft.world.entity.LivingEntity target)) return;
        if (target.level().isClientSide()) return;

        // 如果目标在效果消失时已经死了，就不再触发
        if (target.isDeadOrDying()) return;

        int instanceLevel = event.getEffectInstance().getAmplifier() + 1;   // 本次实例的真实等级
        long now = target.level().getGameTime();

        int recordedLevel = target.getPersistentData().getInt("prana_level");
        long expireAt = target.getPersistentData().getLong("prana_expire_at");
        boolean hasOwner = target.getPersistentData().hasUUID("prana_owner");

        // 三重校验：有施法者记录 + 层数吻合 + 到期时刻吻合
        // 只有三条同时成立，才认定"这一层是斩勘神形叠出来的"
        boolean fromItem = hasOwner
                && recordedLevel == instanceLevel
                && expireAt > 0
                && Math.abs(now - expireAt) <= 2;

        int recordedCount = target.getPersistentData().getInt("prana_count");
        java.util.UUID ownerUUID = hasOwner ? target.getPersistentData().getUUID("prana_owner") : null;

        // 关键：处理前先把记录清空，避免残留数据污染下一次（指令给的 / 别人的）
        target.getPersistentData().remove("prana_owner");
        target.getPersistentData().remove("prana_count");
        target.getPersistentData().remove("prana_level");
        target.getPersistentData().remove("prana_expire_at");

        // 等级上限 10：防止指令给超高 amplifier → 一次生成几十上百个闪电实体
        int level = Math.min(fromItem ? recordedLevel : instanceLevel, 10);

        if (fromItem) {
            Player player = target.level().getServer().getPlayerList().getPlayer(ownerUUID);
            if (player == null) return;             // 施法者离线 → 不结算
            int count = recordedCount <= 0 ? 1 : recordedCount;
            strikeLightning(target, player, level, count);
            return;
        }

        // 指令/其它来源赋予的【神君】：按效果等级劈雷，只有闪电本身的伤害
        strikeLightning(target, null, level, 1);
    }

    /** 劈下真实闪电并附加额外伤害（初始化入口） */
    private void strikeLightning(net.minecraft.world.entity.LivingEntity target, Player player, int totalLevel, int itemCount) {
        if (!(target.level() instanceof ServerLevel serverLevel)) return;

        // 给目标打上标志位，防止劈雷时的伤害触发叠层
        target.getPersistentData().putBoolean("prana_striking", true);

        // 有施法者才算 66% 攻击力额外伤害；指令赋予时 player 为 null
        float bonusDamage = 0.0f;
        if (player != null) {
            bonusDamage = (float) (player.getAttributeValue(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE) * 0.66f * itemCount);
        }

        // 开始递归劈雷，从第 0 道开始
        strikeSingleLightning(target, player, totalLevel, bonusDamage, 0);
    }

    /** 单次雷击调度器（每 2 tick 执行一次） */
    private void strikeSingleLightning(net.minecraft.world.entity.LivingEntity target, Player player, int totalLevel, float bonusDamage, int currentCount) {
        // 结束条件：目标死了、施法者下线了（无施法者不算）、或者雷劈完了
        if (target == null || !target.isAlive() || (player != null && player.isRemoved()) || currentCount >= totalLevel) {
            if (target != null) {
                target.getPersistentData().remove("prana_striking");
            }
            return;
        }

        if (!(target.level() instanceof ServerLevel serverLevel)) {
            // 目标换维度/区块卸载：必须清掉标志，否则这个目标以后再也叠不上层
            target.getPersistentData().remove("prana_striking");
            return;
        }

        // 1. 劈下这一道真实的原版闪电
        var bolt = net.minecraft.world.entity.EntityType.LIGHTNING_BOLT.create(serverLevel);
        if (bolt != null) {
            // 随机偏移一点，避免闪电完全重合在一个点
            double offsetX = (serverLevel.random.nextDouble() - 0.5) * 1.5;
            double offsetZ = (serverLevel.random.nextDouble() - 0.5) * 1.5;
            bolt.moveTo(target.getX() + offsetX, target.getY(), target.getZ() + offsetZ);
            serverLevel.addFreshEntity(bolt);
        }

        // 2. 额外造成 66% 攻击力伤害（走护甲）——只有存在施法者时才加
        if (player != null && bonusDamage > 0.0f) {
            target.invulnerableTime = 0; // 清空无敌帧确保每一道额外伤害都能打满
            hurtThroughArmor(target, bonusDamage, player);
        }

        // 3. 延迟 2 tick 后，劈下一道雷
        later(serverLevel, 2, () -> strikeSingleLightning(target, player, totalLevel, bonusDamage, currentCount + 1));
    }

    /** 倏忽恩赐：受击充能，满层释放半圆攻击 */
    private void onShuhusGiftHurt(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        if (!(event.getEntity() instanceof Player player)) return;
        if (player.level().isClientSide()) return;

        var curiosOpt = CuriosApi.getCuriosInventory(player);
        if (curiosOpt.isEmpty()) return;
        var handlerOpt = curiosOpt.get().getStacksHandler("charm");
        if (handlerOpt.isEmpty()) return;

        var stacks = handlerOpt.get().getStacks();
        for (int i = 0; i < stacks.getSlots(); i++) {
            var stack = stacks.getStackInSlot(i);
            if (stack.is(Moditems.Shuhus_Gift.get())) {
                int current = stack.getOrDefault(ModDataComponents.SHUHU_STACKS.get(), 0);
                current++;

                if (current >= 5) {
                    // 满层触发
                    current = 0;
                    triggerShuhusGiftAttack(player);
                }
                stack.set(ModDataComponents.SHUHU_STACKS.get(), current);
            }
        }
    }

    /** 倏忽恩赐：追加攻击逻辑 */
    private void triggerShuhusGiftAttack(Player player) {
        if (!(player.level() instanceof ServerLevel serverLevel)) return;

        // 基础数据
        float damage = player.getMaxHealth() * 1.30f;
        float healAmount = player.getMaxHealth() * 0.25f;

        // 回复生命
        player.heal(healAmount);

        // 正前方半圆判定
        var lookVec = player.getLookAngle();
        var startPos = player.position().add(0, 1.0, 0); // 粒子高度1格
        var entities = player.level().getEntitiesOfClass(
                net.minecraft.world.entity.LivingEntity.class,
                player.getBoundingBox().inflate(3.5),
                e -> e.isAlive() && !(e instanceof Player) && !isTamed(e)
        );

        for (var entity : entities) {
            // 判断是否在正前方（点积 > 0 表示前方 180 度）
            var targetVec = entity.position().subtract(player.position()).normalize();
            if (lookVec.dot(targetVec) > 0) {
                // 造成伤害（走护甲）
                entity.invulnerableTime = 0;
                hurtThroughArmor(entity, damage, player);
            }
        }

        // === 视觉效果：半圆形粒子 ===
        Vector3f[] colors = {
                new Vector3f(0.2f, 0.8f, 0.2f), // 绿色
                new Vector3f(0.5f, 1.0f, 0.5f), // 淡绿色
                new Vector3f(1.0f, 0.0f, 0.0f), // 红色
                new Vector3f(1.0f, 0.8f, 0.0f)  // 金色
        };

        // 画一个半径为 3 的半圆
        for (float angle = -90; angle <= 90; angle += 5) {
            double rad = Math.toRadians(angle);
            // 算玩家面向的角度
            double baseAngle = Math.atan2(lookVec.z, lookVec.x);
            double finalAngle = baseAngle + rad;

            for (double r = 1.0; r <= 3.0; r += 0.5) {
                double x = player.getX() + Math.cos(finalAngle) * r;
                double z = player.getZ() + Math.sin(finalAngle) * r;
                double y = player.getY() + 0.2 + (serverLevel.random.nextDouble() * 0.8); // 高度 0.2 到 1.0

                // 随机颜色
                var color = colors[serverLevel.random.nextInt(colors.length)];
                serverLevel.sendParticles(
                        new DustParticleOptions(color, 1.0f),
                        x, y, z,
                        1, 0, 0, 0, 0
                );
            }
        }
        // 增加一些额外炸开的散落粒子
        for (int i = 0; i < 50; i++) {
            var color = colors[serverLevel.random.nextInt(colors.length)];
            serverLevel.sendParticles(
                    new DustParticleOptions(color, 1.0f),
                    player.getX(), player.getY() + 1.0, player.getZ(),
                    1, 3.0, 1.0, 3.0, 0.05
            );
        }

        // 播放音效（类似风击或横扫）
        player.level().playSound(null, player.getX(), player.getY(), player.getZ(),
                SoundEvents.PLAYER_ATTACK_SWEEP, SoundSource.PLAYERS, 1.5F, 1.0F);
    }

    /** 避厄：受到伤害降低 18% */
    private void onMisfortuneAvoidanceHurt(net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent event) {
        // 任何生物只要身上有避厄，就享受 18% 减伤（玩家 / 自己驯服的生物 / 其它模组生物）
        var entity = event.getEntity();
        if (entity.level().isClientSide()) return;

        if (entity.hasEffect(ModEffects.MISFORTUNE_AVOIDANCE)) {
            event.setAmount(event.getAmount() * 0.82f);
        }
    }

    /** 乾清坤夷，否极泰来：光环、充能、触发回血 */
    private void onBleakBreedsBlissTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return;
        if (player.tickCount % 20 != 0) return; // 每秒检查一次

        long currentTime = player.level().getGameTime();
        boolean hasAura = false;

        var curiosOpt = CuriosApi.getCuriosInventory(player);
        if (curiosOpt.isEmpty()) return;
        var handlerOpt = curiosOpt.get().getStacksHandler("charm");
        if (handlerOpt.isEmpty()) return;

        var stacks = handlerOpt.get().getStacks();
        for (int i = 0; i < stacks.getSlots(); i++) {
            var stack = stacks.getStackInSlot(i);
            if (stack.is(Moditems.Bleak_Breeds_Bliss.get())) {
                hasAura = true;

                // 初始化充能
                if (!stack.has(ModDataComponents.BLEAK_CHARGES.get())) {
                    stack.set(ModDataComponents.BLEAK_CHARGES.get(), 1);
                }

                int charges = stack.getOrDefault(ModDataComponents.BLEAK_CHARGES.get(), 1);
                String rechargeKey = "bleak_next_recharge_" + i;
                long nextRecharge = player.getPersistentData().getLong(rechargeKey);

                // 如果计时器没启动且没满次数，启动计时
                if (nextRecharge == 0 && charges < 2) {
                    nextRecharge = currentTime + 600;
                    player.getPersistentData().putLong(rechargeKey, nextRecharge);
                }

                // 恢复充能（每 30 秒恢复 1 次）
                if (charges < 2 && currentTime >= nextRecharge) {
                    charges++;
                    stack.set(ModDataComponents.BLEAK_CHARGES.get(), charges);

                    if (charges < 2) {
                        player.getPersistentData().putLong(rechargeKey, currentTime + 600);
                    } else {
                        player.getPersistentData().putLong(rechargeKey, 0); // 满了就不计时了
                    }
                }

                // 触发回血
                if (player.getHealth() <= player.getMaxHealth() * 0.5f && charges > 0) {
                    float missingHp = player.getMaxHealth() - player.getHealth();
                    float healAmount = missingHp * 0.90f;
                    player.heal(healAmount);

                    // 消耗充能
                    charges--;
                    stack.set(ModDataComponents.BLEAK_CHARGES.get(), charges);

                    // 如果消耗后次数没满，开始计时
                    if (charges < 2) {
                        player.getPersistentData().putLong(rechargeKey, currentTime + 600);
                    }

                    // 播放特效：品红、粉色、紫色粒子
                    if (player.level() instanceof ServerLevel serverLevel) {
                        Vector3f[] colors = {
                                new Vector3f(1.0f, 0.0f, 1.0f), // 品红色 (Magenta)
                                new Vector3f(1.0f, 0.75f, 0.8f), // 粉色 (Pink)
                                new Vector3f(0.5f, 0.0f, 0.5f)   // 紫色 (Purple)
                        };

                        for (int j = 0; j < 60; j++) {
                            var color = colors[serverLevel.random.nextInt(colors.length)];
                            serverLevel.sendParticles(new DustParticleOptions(color, 1.5f),
                                    player.getX(), player.getY() + 1.0, player.getZ(),
                                    1, 0.5, 0.5, 0.5, 0.05);
                        }

                        serverLevel.playSound(null, player.getX(), player.getY(), player.getZ(),
                                SoundEvents.PLAYER_LEVELUP, SoundSource.PLAYERS, 1.0F, 1.2F);
                    }
                }
            }
        }

        // 光环：给周围 5 格内的友方（玩家 + 自己驯服的生物，含自己）上 避厄 效果
        if (hasAura) {
            var allies = getAllies(player, 5.0);
            if (!allies.contains(player)) {
                allies.add(player);
            }
            for (var ally : allies) {
                ally.addEffect(new MobEffectInstance(ModEffects.MISFORTUNE_AVOIDANCE, 40, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()), player);
            }
        }
    }

    private void onOneWithTheSwordHit(net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent event) {
        var source = event.getSource();
        if (!(source.getEntity() instanceof Player player)) return;
        if (source.getEntity() == event.getEntity()) return;
        if (!(event.getEntity() instanceof net.minecraft.world.entity.LivingEntity target)) return;
        if (target.isDeadOrDying()) return;
        if (player.level().isClientSide()) return;

        int count = countCharmItems(player, Moditems.One_With_The_Sword.get());
        if (count == 0) return;

        // 1. 攻击后获得 5 秒（100 tick）智剑连心
        player.addEffect(new MobEffectInstance(ModEffects.SOULSTEEL_SYNC, 100, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));

        // 2. 60% 概率额外造成 50% 攻击力伤害
        //    注意：LivingIncomingDamageEvent 发生在护甲计算之前，
        //    这里 setAmount 加进去的是"原始伤害"，之后照常过护甲/减伤，不是真伤
        if (player.getRandom().nextFloat() < 0.60f) {
            float extra = (float) (player.getAttributeValue(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE) * 0.50f * count);
            event.setAmount(event.getAmount() + extra);
        }

        // 3. 65% 概率冻结目标 5 秒（100 tick）
        if (player.getRandom().nextFloat() < 0.65f) {
            target.addEffect(new MobEffectInstance(ModEffects.FREEZE, 100, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));
        }
    }

    /** 生息：受击就回血（被盾牌挡掉的不算）；回血量按"施加者的生命上限"计算 */
    private void onInvigorationHurt(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        var entity = event.getEntity();
        if (entity.level().isClientSide()) return;
        if (!entity.hasEffect(ModEffects.INVIGORATION)) return;

        // 原始伤害为 0（比如被冻结到 0 攻击力的生物打一下）不算"受击"
        if (event.getOriginalDamage() <= 0) return;

        // 被盾牌完全挡下 → 玩家没吃到伤害 → 不回
        if (event.getNewDamage() <= 0 && event.getBlockedDamage() > 0) return;

        if (entity.isDeadOrDying()) return;

        // 回血量：优先按施加者（佩戴者）的生命上限算；没有施加者时退回自身
        float baseMaxHealth = entity.getMaxHealth();
        var data = entity.getPersistentData();
        if (data.hasUUID("invigoration_source") && entity.level() instanceof ServerLevel serverLevel) {
            var applier = serverLevel.getEntity(data.getUUID("invigoration_source"));
            if (applier instanceof net.minecraft.world.entity.LivingEntity source) {
                baseMaxHealth = source.getMaxHealth();
            }
        }

        float heal = baseMaxHealth * 0.054f + 14.4f;
        entity.heal(heal);
    }

    /** 奔走悬壶济世长：每 20 秒给自身与 5 格内友方挂 10 秒【生息】 */
    private void onGourdfulOfElixirTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return;

        // 每 20 秒（400 tick）触发一次
        if (player.tickCount % 400 != 0) return;

        int count = countCharmItems(player, Moditems.Gourdful_Of_Elixir.get());
        if (count == 0) return;

        for (var ally : getAllies(player, 5.0)) {
            // getAllies 用的是方框，这里补一次"半径 5 格的圆"过滤
            if (ally != player && ally.distanceToSqr(player) > 25.0) continue;
            // 第二个参数 = 施加者，用于让【生息】按佩戴者的生命上限回血
            ally.addEffect(new MobEffectInstance(ModEffects.INVIGORATION, 200, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()), player);
        }
    }

    /** 奔走悬壶济世长：5 格内队友受到致命伤害时免疫死亡并回血（冷却 60 秒） */
    private void onGourdfulOfElixirProtect(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Pre event) {
        var target = event.getEntity();
        if (target.level().isClientSide()) return;
        if (event.getNewDamage() <= 0) return;

        // 会不会被打死（此时护甲/抗性已结算，只剩伤害吸收还没扣）
        float surviveThreshold = target.getHealth() + target.getAbsorptionAmount();
        if (event.getNewDamage() < surviveThreshold) return;

        if (!(target.level() instanceof ServerLevel serverLevel)) return;

        // 找范围内佩戴者（饰品只有玩家能戴，所以这里用 Player.class 是对的）
        for (Player carrier : serverLevel.getEntitiesOfClass(
                Player.class, target.getBoundingBox().inflate(5.0))) {
            if (carrier == target) continue;                                        // 不含自己
            if (target.distanceToSqr(carrier) > 25.0) continue;                     // 圆形范围
            if (countCharmItems(carrier, Moditems.Gourdful_Of_Elixir.get()) == 0) continue;
            if (carrier.getCooldowns().isOnCooldown(Moditems.Gourdful_Of_Elixir.get())) continue;
            if (!getAllies(carrier, 5.0).contains(target)) continue;                // 必须是"队友"（玩家或他的驯服生物）

            // 1. 抹掉这一下伤害 → 不会死亡
            event.setNewDamage(0);

            // 2. 立刻治疗：佩戴者 18% 生命上限 + 48
            float heal = carrier.getMaxHealth() * 0.18f + 48.0f;
            target.heal(heal);

            // 3. 冷却 60 秒（吃 CDR，用原版冷却遮罩）
            float reduction = getCooldownReduction(carrier);
            int actualCooldown = (int) (1200 * (1.0f - reduction));
            carrier.getCooldowns().addCooldown(Moditems.Gourdful_Of_Elixir.get(), actualCooldown);

            // 4. 蓝白粒子 + 水花音效（在"被救者身上"播放）
            double px = target.getX();
            double py = target.getY() + target.getBbHeight() * 0.5;
            double pz = target.getZ();

            serverLevel.sendParticles(
                    new DustParticleOptions(new Vector3f(0.45f, 0.75f, 1.0f), 1.0f),
                    px, py, pz, 40, 0.45, 0.6, 0.45, 0.05);
            serverLevel.sendParticles(
                    new DustParticleOptions(new Vector3f(1.0f, 1.0f, 1.0f), 0.8f),
                    px, py, pz, 30, 0.40, 0.5, 0.40, 0.03);

            serverLevel.playSound(null, px, py, pz,
                    SoundEvents.GENERIC_SPLASH, SoundSource.PLAYERS, 1.0F, 1.0F);

            return;
        }
    }

    // ===== 澹月转魄 =====

    // 防止 AoE 造成的伤害再次触发本被动（否则会无限连锁）
    private static boolean crescentAoeRunning = false;

    /** 累加/扣减【朔望】层数，返回所有佩戴实例中的最高层数 */
    private int bumpCrescentStacks(Player player, int delta) {
        var curiosOpt = CuriosApi.getCuriosInventory(player);
        if (curiosOpt.isEmpty()) return 0;
        var handlerOpt = curiosOpt.get().getStacksHandler("charm");
        if (handlerOpt.isEmpty()) return 0;

        int max = 0;
        var stacks = handlerOpt.get().getStacks();
        for (int i = 0; i < stacks.getSlots(); i++) {
            var stack = stacks.getStackInSlot(i);
            if (!stack.is(Moditems.Crescent_Transmigration.get())) continue;

            int cur = stack.getOrDefault(ModDataComponents.CRESCENT_STACKS.get(), 0);
            cur = Math.max(0, Math.min(cur + delta, 4));
            stack.set(ModDataComponents.CRESCENT_STACKS.get(), cur);
            max = Math.max(max, cur);
        }
        return max;
    }

    /** 给佩戴者叠 1 级【月色】（最多 5 级），时长跟随【转魄】剩余时间 */
    private void gainMoonlightLevel(Player owner) {
        MobEffectInstance state = owner.getEffect(ModEffects.SPECTRAL_TRANSMIGRATION);
        if (state == null) return;   // 不在转魄状态

        MobEffectInstance moon = owner.getEffect(ModEffects.MOONLIGHT);
        int curLevel = moon == null ? 0 : moon.getAmplifier() + 1;
        int newLevel = Math.min(curLevel + 1, 5);

        owner.addEffect(new MobEffectInstance(
                ModEffects.MOONLIGHT, Math.max(20, state.getDuration()), newLevel - 1, false, false));
    }

    /** 澹月转魄：攻击叠层 / 进入转魄 / 转魄期攻击效果 */
    private void onCrescentTransmigrationAttack(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        var source = event.getSource();
        if (!(source.getEntity() instanceof Player player)) return;
        if (source.getEntity() == event.getEntity()) return;
        if (!(event.getEntity() instanceof net.minecraft.world.entity.LivingEntity victim)) return;
        if (player.level().isClientSide()) return;

        // AoE 打出来的伤害不再触发本被动
        if (crescentAoeRunning) return;

        int count = countCharmItems(player, Moditems.Crescent_Transmigration.get());
        if (count == 0) return;

        boolean inState = player.hasEffect(ModEffects.SPECTRAL_TRANSMIGRATION);

        // ===== 1. 叠【朔望】（最多 4 层）=====
        int stacks = bumpCrescentStacks(player, 1);

        // ===== 2. 满 2 层且不在转魄中 → 消耗 2 层，获得 10 秒【转魄】=====
        if (!inState && stacks >= 2) {
            bumpCrescentStacks(player, -2);
            player.addEffect(new MobEffectInstance(ModEffects.SPECTRAL_TRANSMIGRATION, 200, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));
            return;   // 进入的这一刀不追加 AoE / 抽血
        }

        if (!inState) return;

        // ===== 3. 转魄期：目标周围 2 格的圆内生物受伤 =====
        if (!crescentAoeRunning && player.level() instanceof ServerLevel serverLevel) {
            double cx = victim.getX();
            double cy = victim.getY();
            double cz = victim.getZ();
            float aoeDamage = player.getMaxHealth() * 0.75f;

            later(serverLevel, 1, () -> {
                crescentAoeRunning = true;
                try {
                    var hits = serverLevel.getEntitiesOfClass(
                            net.minecraft.world.entity.LivingEntity.class,
                            new net.minecraft.world.phys.AABB(cx - 2, cy - 2, cz - 2, cx + 2, cy + 2, cz + 2),
                            e -> e.isAlive()
                                    && e != player
                                    && !(e instanceof Player)                                              // 不伤任何玩家
                                    && !(e instanceof net.minecraft.world.entity.OwnableEntity ownable
                                    && ownable.getOwner() != null)                                 // 不伤已驯服生物
                    );
                    for (var hit : hits) {
                        // AABB 是方的，再筛成半径 2 格的圆
                        if (hit.distanceToSqr(cx, cy, cz) > 4.0) continue;
                        hit.invulnerableTime = 0;
                        hurtThroughArmor(hit, aoeDamage, player);
                    }
                } finally {
                    crescentAoeRunning = false;
                }

                // 蓝白色粒子
                serverLevel.sendParticles(
                        new DustParticleOptions(new Vector3f(0.5f, 0.8f, 1.0f), 1.0f),
                        cx, cy + 0.5, cz, 30, 1.2, 0.6, 1.2, 0.05);
                serverLevel.sendParticles(
                        new DustParticleOptions(new Vector3f(1.0f, 1.0f, 1.0f), 0.8f),
                        cx, cy + 0.5, cz, 20, 1.0, 0.5, 1.0, 0.03);
            });
        }

        // ===== 4. 转魄期：抽取 5 格内队友 5% 生命上限（最低保留 1 点）=====
        for (var ally : getAllies(player, 5.0)) {
            if (ally == player) continue;
            if (ally.distanceToSqr(player) > 25.0) continue;

            float drop = ally.getMaxHealth() * 0.05f;
            float newHp = Math.max(1.0f, ally.getHealth() - drop);
            if (newHp < ally.getHealth()) {
                ally.setHealth(newHp);   // 直接扣血
                gainMoonlightLevel(player);   // 抽血也算"生命值降低" → 叠 1 级月色
            }
        }
    }

    /** 澹月转魄：转魄期间，玩家或 5 格内队友掉血 → 佩戴者叠【月色】 */
    private void onCrescentMoonlightGain(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        var hurt = event.getEntity();
        if (hurt.level().isClientSide()) return;
        if (event.getNewDamage() <= 0) return;

        // 这里找的是"佩戴者"，只有玩家能戴饰品，用 Player.class 是正确的
        for (Player owner : hurt.level().getEntitiesOfClass(Player.class, hurt.getBoundingBox().inflate(5.0))) {
            if (countCharmItems(owner, Moditems.Crescent_Transmigration.get()) == 0) continue;

            MobEffectInstance state = owner.getEffect(ModEffects.SPECTRAL_TRANSMIGRATION);
            if (state == null) continue;   // 不在转魄状态

            boolean self = hurt == owner;
            boolean ally = !self
                    && hurt.distanceToSqr(owner) <= 25.0
                    && isAllyAttacker(owner, hurt);
            if (!self && !ally) continue;

            gainMoonlightLevel(owner);
        }


    }

    /** 亢心：造成的伤害提高 10% × 等级 */
    private void onRighteousHeartDamage(net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent event) {
        if (event.getEntity().level().isClientSide()) return;

        // 造成伤害的一方（玩家、生物、或弹射物的射手）
        if (!(event.getSource().getEntity() instanceof net.minecraft.world.entity.LivingEntity attacker)) return;

        MobEffectInstance inst = attacker.getEffect(ModEffects.RIGHTEOUS_HEART);
        if (inst == null) return;

        int level = inst.getAmplifier() + 1;
        event.setAmount(event.getAmount() * (1.0f + 0.10f * level));
    }

    /** 亢心（饰品）：攻击叠 1 级【亢心】，最多 6 级，持续 10 秒 */
    private void onRighteousHeartHit(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        var source = event.getSource();
        if (!(source.getEntity() instanceof Player player)) return;
        if (source.getEntity() == event.getEntity()) return;
        if (player.level().isClientSide()) return;

        int count = countCharmItems(player, Moditems.Righteous_Heart.get());
        if (count == 0) return;

        MobEffectInstance existing = player.getEffect(ModEffects.RIGHTEOUS_HEART);
        int currentLevel = existing == null ? 0 : existing.getAmplifier() + 1;
        int newLevel = Math.min(currentLevel + 1, 6);

        player.addEffect(new MobEffectInstance(ModEffects.RIGHTEOUS_HEART, 200, newLevel - 1, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));
    }

    /** 禳命：佩戴者与 5 格内队友攻击时回复生命；佩戴者与队友血量低于 50% 时额外治疗 */
    private void onDivineProvisionHeal(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        var source = event.getSource();
        if (!(source.getEntity() instanceof net.minecraft.world.entity.LivingEntity attacker)) return;
        if (attacker == event.getEntity()) return;
        if (attacker.level().isClientSide()) return;

        // 找到攻击者附近的"佩戴者"（只有玩家能戴饰品，用 Player.class 是对的）
        for (Player owner : attacker.level().getEntitiesOfClass(Player.class, attacker.getBoundingBox().inflate(5.0))) {
            if (!owner.hasEffect(ModEffects.DIVINE_PROVISION)) continue;

            boolean self = attacker == owner;
            boolean ally = !self
                    && attacker.distanceToSqr(owner) <= 25.0
                    && isAllyAttacker(owner, attacker);
            if (!self && !ally) continue;

            // 治疗量：佩戴者 4.5% 生命上限 + 12
            float healAmount = owner.getMaxHealth() * 0.045f + 12.0f;

            // 1. 攻击者本人回复（真的回了血才解负面）
            healAndCleanse(attacker, healAmount);

            // 2. 血量低于 50% 的佩戴者 / 队友额外获得同样治疗
            if (owner != attacker && owner.getHealth() < owner.getMaxHealth() * 0.5f) {
                healAndCleanse(owner, healAmount);
            }
            for (var allyEntity : getAllies(owner, 5.0)) {
                if (allyEntity == owner || allyEntity == attacker) continue;
                if (allyEntity.distanceToSqr(owner) > 25.0) continue;
                if (allyEntity.getHealth() < allyEntity.getMaxHealth() * 0.5f) {
                    healAndCleanse(allyEntity, healAmount);
                }
            }
        }
    }

    /** 治疗；只要目标因【禳命】获得治疗（哪怕已满血），玩家就解除 1 个负面效果 */
    private void healAndCleanse(net.minecraft.world.entity.LivingEntity target, float amount) {
        target.heal(amount);

        if (target instanceof Player player) {
            cleanseOneDebuff(player);
        }
    }

    /** 随机解除玩家身上的 1 个负面效果 */
    private void cleanseOneDebuff(Player player) {
        java.util.List<net.minecraft.core.Holder<net.minecraft.world.effect.MobEffect>> harmful = new java.util.ArrayList<>();
        for (MobEffectInstance inst : player.getActiveEffects()) {
            if (inst.getEffect().value().getCategory() == net.minecraft.world.effect.MobEffectCategory.HARMFUL) {
                harmful.add(inst.getEffect());
            }
        }
        if (harmful.isEmpty()) return;

        player.removeEffect(harmful.get(player.getRandom().nextInt(harmful.size())));
    }

    /** 凭附·气通天真：攻击时获得 15 秒【禳命】 */
    private void onPossessionHit(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        var source = event.getSource();
        if (!(source.getEntity() instanceof Player player)) return;
        if (source.getEntity() == event.getEntity()) return;
        if (player.level().isClientSide()) return;

        if (countCharmItems(player, Moditems.Possession.get()) == 0) return;

        player.addEffect(new MobEffectInstance(ModEffects.DIVINE_PROVISION, 300, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));
    }

    /** 烬煨：受到的伤害提高 15% + 每级额外 5% */
    private void onAshenRoastHurt(net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent event) {
        var entity = event.getEntity();
        if (entity.level().isClientSide()) return;

        MobEffectInstance inst = entity.getEffect(ModEffects.ASHEN_ROAST);
        if (inst == null) return;

        int level = inst.getAmplifier() + 1;
        float increase = 0.15f + 0.05f * (level - 1);   // I→15%, II→20%, III→25%…

        event.setAmount(event.getAmount() * (1.0f + increase));
    }

    /** 四示八权，纤滋精味：攻击使目标叠【烬煨】，并记录施加者 */
    private void onQuartetFinesseHit(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        var source = event.getSource();
        if (!(source.getEntity() instanceof Player player)) return;
        if (source.getEntity() == event.getEntity()) return;
        if (!(event.getEntity() instanceof net.minecraft.world.entity.LivingEntity target)) return;
        if (player.level().isClientSide()) return;

        if (countCharmItems(player, Moditems.Quartet_Finesse.get()) == 0) return;

        MobEffectInstance existing = target.getEffect(ModEffects.ASHEN_ROAST);
        int currentLevel = existing == null ? 0 : existing.getAmplifier() + 1;
        int newLevel = Math.min(currentLevel + 1, 5);

        target.addEffect(new MobEffectInstance(ModEffects.ASHEN_ROAST, 200, newLevel - 1, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));

        // 记录施加者，给每秒结算用
        target.getPersistentData().putUUID("quartet_owner", player.getUUID());

        // 立即点燃，让它看起来在烧
        target.igniteForSeconds(2.0F);
        target.invulnerableTime = 0;
    }

    /** 四示八权，纤滋精味：带【烬煨】的目标视为灼烧，每秒受 180% 佩戴者攻击力伤害 */
    private void onQuartetFinesseTick(net.neoforged.neoforge.event.tick.EntityTickEvent.Post event) {
        // 这个事件对所有实体都会触发，先筛出生物
        if (!(event.getEntity() instanceof net.minecraft.world.entity.LivingEntity entity)) return;
        if (entity.level().isClientSide()) return;
        if (entity.tickCount % 20 != 0) return;                   // 每秒一次
        if (!entity.hasEffect(ModEffects.ASHEN_ROAST)) return;    // 必须有烬煨

        var data = entity.getPersistentData();
        if (!data.hasUUID("quartet_owner")) return;

        var server = entity.getServer();
        if (server == null) return;
        Player owner = server.getPlayerList().getPlayer(data.getUUID("quartet_owner"));
        if (owner == null) return;                                 // 佩戴者离线就不结算

        // 视为【灼烧】：持续点燃
        entity.igniteForSeconds(2.0F);
        entity.invulnerableTime = 0;

        // 每秒受到 180% 佩戴者攻击力的伤害（通过护甲计算）
        float damage = (float) (owner.getAttributeValue(
                net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE) * 1.80f);
        hurtThroughArmor(entity, damage, owner);
    }

    /** 雷狩·伤害强化：造成的伤害提高 60% */
    private void onThunderhuntDamage(net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent event) {
        if (event.getEntity().level().isClientSide()) return;

        // 造成伤害的一方（玩家、生物、或弹射物射手）
        if (!(event.getSource().getEntity() instanceof net.minecraft.world.entity.LivingEntity attacker)) return;
        if (!attacker.hasEffect(ModEffects.THUNDERHUNT_DAMAGE)) return;

        event.setAmount(event.getAmount() * 1.60f);
    }

    /** 雷狩（饰品）：佩戴者攻击后获得 10 秒【雷狩·伤害强化】 */
    private void onThunderhuntOwnerHit(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        var source = event.getSource();
        if (!(source.getEntity() instanceof Player player)) return;
        if (source.getEntity() == event.getEntity()) return;
        if (player.level().isClientSide()) return;

        if (countCharmItems(player, Moditems.Thunderhunt.get()) == 0) return;

        player.addEffect(new MobEffectInstance(ModEffects.THUNDERHUNT_DAMAGE, 200, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));
    }

    /** 雷狩（饰品）：5 格内队友攻击时，额外造成佩戴者 110% 攻击力的伤害（并入本次伤害，走护甲） */
    private void onThunderhuntAllyHit(net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent event) {
        var source = event.getSource();
        if (!(source.getEntity() instanceof net.minecraft.world.entity.LivingEntity attacker)) return;
        if (attacker == event.getEntity()) return;
        if (attacker.level().isClientSide()) return;

        for (Player owner : attacker.level().getEntitiesOfClass(Player.class, attacker.getBoundingBox().inflate(5.0))) {
            if (owner == attacker) continue;                                       // 佩戴者自己的攻击不算"队友"
            if (countCharmItems(owner, Moditems.Thunderhunt.get()) == 0) continue;
            if (attacker.distanceToSqr(owner) > 25.0) continue;                    // 圆形 5 格
            if (!isAllyAttacker(owner, attacker)) continue;               // 必须是队友（玩家或他的驯服生物）

            float extra = (float) (owner.getAttributeValue(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE) * 1.10f);
            event.setAmount(event.getAmount() + extra);
            return;   // 多个佩戴者只取最近命中的那个，避免叠乘
        }
    }

    // 闪铄：反击结算期间不再接受新的反击，防止两个佩戴者互相无限弹
    private static boolean flashforgeCountering = false;

    /** 闪铄：受击后恢复饥饿值与饱食度，并反击攻击者及其周围 2 格内的敌人 */
    private void onFlashforgeHurt(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        if (!(event.getEntity() instanceof Player player)) return;
        if (player.level().isClientSide()) return;
        if (event.getNewDamage() <= 0) return;
        if (flashforgeCountering) return;

        if (countCharmItems(player, Moditems.Flashforge.get()) == 0) return;

        var source = event.getSource();
        if (!(source.getEntity() instanceof net.minecraft.world.entity.LivingEntity attacker)) return;
        if (attacker == player) return;

        // 1. 恢复 15 点饥饿值与饱食度
        restoreFood(player, 15);

        if (!(player.level() instanceof ServerLevel serverLevel)) return;

        // 2. 延迟 1 tick 反击（避免在伤害事件里嵌套 hurt）
        later(serverLevel, 1, () -> {
            if (player.isRemoved() || !attacker.isAlive()) return;

            float atk = (float) player.getAttributeValue(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE);

            flashforgeCountering = true;
            try {
                // 2.1 反击攻击者：120%
                attacker.invulnerableTime = 0;
                hurtThroughArmor(attacker, atk * 1.20f, player);

                // 2.2 攻击者 2 格内的非友方生物：60%
                for (var nearby : serverLevel.getEntitiesOfClass(
                        net.minecraft.world.entity.LivingEntity.class,
                        attacker.getBoundingBox().inflate(2.0),
                        e -> e.isAlive()
                                && e != player
                                && e != attacker
                                && !(e instanceof Player)
                                && !(e instanceof net.minecraft.world.entity.OwnableEntity ownable
                                && ownable.getOwner() != null))) {
                    // AABB 是方的，再筛成半径 2 格的圆
                    if (nearby.distanceToSqr(attacker) > 4.0) continue;
                    nearby.invulnerableTime = 0;
                    hurtThroughArmor(nearby, atk * 0.60f, player);
                }
            } finally {
                flashforgeCountering = false;
            }

            // 3. 攻击者身上冒火焰粒子
            serverLevel.sendParticles(
                    net.minecraft.core.particles.ParticleTypes.FLAME,
                    attacker.getX(), attacker.getY() + attacker.getBbHeight() * 0.5, attacker.getZ(),
                    30, 0.5, 0.6, 0.5, 0.02);
            });
    }

    // ===== 烟斜雾横，氛氲化生 =====

    // 防止范围伤害再次触发本被动
    private static boolean mistAoeRunning = false;

    /** 增减【浮元】层数（0~5），返回所有佩戴实例中的最高层数 */
    private int bumpMistStacks(Player player, int delta) {
        var curiosOpt = CuriosApi.getCuriosInventory(player);
        if (curiosOpt.isEmpty()) return 0;
        var handlerOpt = curiosOpt.get().getStacksHandler("charm");
        if (handlerOpt.isEmpty()) return 0;

        int max = 0;
        var stacks = handlerOpt.get().getStacks();
        for (int i = 0; i < stacks.getSlots(); i++) {
            var stack = stacks.getStackInSlot(i);
            if (!stack.is(Moditems.Mistdance_Manifest.get())) continue;

            int cur = stack.getOrDefault(ModDataComponents.MIST_STACKS.get(), 0);
            cur = Math.max(0, Math.min(cur + delta, 5));
            stack.set(ModDataComponents.MIST_STACKS.get(), cur);
            max = Math.max(max, cur);
        }
        return max;
    }

    /** 烟斜雾横：攻击时消耗【浮元】触发整套效果 */
    private void onMistdanceHit(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        var source = event.getSource();
        if (!(source.getEntity() instanceof Player player)) return;
        if (source.getEntity() == event.getEntity()) return;
        if (!(event.getEntity() instanceof net.minecraft.world.entity.LivingEntity target)) return;
        if (target.isDeadOrDying()) return;
        if (player.level().isClientSide()) return;
        if (mistAoeRunning) return;

        if (countCharmItems(player, Moditems.Mistdance_Manifest.get()) == 0) return;

        // 身上没有【浮元】→ 这一刀不触发，改为获得 3 层
        int stacks = bumpMistStacks(player, 0);
        if (stacks <= 0) {
            bumpMistStacks(player, 3);
            return;
        }

        // 有【浮元】→ 消耗 1 层，触发效果
        bumpMistStacks(player, -1);

        float atk = (float) player.getAttributeValue(
                net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE);

        // 1. 额外 75% 攻击力打目标（过护甲）
        target.getPersistentData().putUUID("mist_owner", player.getUUID());
        target.getPersistentData().putLong("mist_time", player.level().getGameTime());
        hurtThroughArmor(target, atk * 0.75f, player);

        // 2. 解除自己与 5 格内队友各 1 个负面 + 回血
        float healAmount = atk * 0.12f + 36.0f;
        healAndCleanse(player, healAmount);
        for (var ally : getAllies(player, 5.0)) {
            if (ally == player) continue;
            if (ally.distanceToSqr(player) > 25.0) continue;
            healAndCleanse(ally, healAmount);
        }

        // 3. 目标周围 5 格的圆内（2 格高）非友方生物受伤 + 粉色粒子
        if (player.level() instanceof ServerLevel serverLevel) {
            double cx = target.getX();
            double cy = target.getY();
            double cz = target.getZ();
            float aoeDamage = atk * 0.75f;

            var hits = serverLevel.getEntitiesOfClass(
                    net.minecraft.world.entity.LivingEntity.class,
                    new net.minecraft.world.phys.AABB(cx - 5, cy - 2, cz - 5, cx + 5, cy + 2, cz + 5),
                    e -> e.isAlive() && isAoeTargetValid(player, e)
            );

            mistAoeRunning = true;
            try {
                for (var hit : hits) {
                    if (hit.distanceToSqr(cx, cy, cz) > 25.0) continue;

                    // 标记：范围伤害打死也算玩家击杀
                    hit.getPersistentData().putUUID("mist_owner", player.getUUID());
                    hit.getPersistentData().putLong("mist_time", player.level().getGameTime());

                    hurtThroughArmor(hit, aoeDamage, player);
                }
            } finally {
                mistAoeRunning = false;
            }

            // 粉红色粒子
            serverLevel.sendParticles(
                    new DustParticleOptions(new Vector3f(1.0f, 0.35f, 0.85f), 1.2f),
                    cx, cy + 0.5, cz, 80, 5.0, 1.0, 5.0, 0.02);
        }
    }

    /** 烟斜雾横：击杀（含范围伤害击杀）获得 1 层【浮元】 */
    private void onMistdanceKill(net.neoforged.neoforge.event.entity.living.LivingDeathEvent event) {
        var dead = event.getEntity();
        if (dead.level().isClientSide()) return;

        Player owner = null;

        // 1. 直接击杀（player_attack 类伤害）
        if (dead.getKillCredit() instanceof Player credit) {
            owner = credit;
        }
        // 2. 范围伤害击杀（mob_attack 无归属，用标记找回）
        else if (dead.getPersistentData().hasUUID("mist_owner")) {
            long when = dead.getPersistentData().getLong("mist_time");
            if (dead.level().getGameTime() - when <= 40) {
                var server = dead.getServer();
                if (server != null) {
                    owner = server.getPlayerList().getPlayer(dead.getPersistentData().getUUID("mist_owner"));
                }
            }
        }

        dead.getPersistentData().remove("mist_owner");
        dead.getPersistentData().remove("mist_time");

        if (owner == null) return;
        if (countCharmItems(owner, Moditems.Mistdance_Manifest.get()) == 0) return;

        bumpMistStacks(owner, 1);
    }

    /** 崇高的客体：攻击回复 3 点饥饿值/饱和度，并为每件饰品各叠 1 层【升格】 */
    private void onSublimeObjectHit(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        var source = event.getSource();
        if (!(source.getEntity() instanceof Player player)) return;
        if (source.getEntity() == event.getEntity()) return;
        if (player.level().isClientSide()) return;

        if (countCharmItems(player, Moditems.Sublime_Object.get()) == 0) return;

        // 1. 回饥饿值与饱和度
        restoreFood(player, 3);

        // 2. 每件独立叠层（最多 10）
        var curiosOpt = CuriosApi.getCuriosInventory(player);
        if (curiosOpt.isEmpty()) return;
        var handlerOpt = curiosOpt.get().getStacksHandler("charm");
        if (handlerOpt.isEmpty()) return;

        var stacks = handlerOpt.get().getStacks();
        for (int i = 0; i < stacks.getSlots(); i++) {
            var stack = stacks.getStackInSlot(i);
            if (!stack.is(Moditems.Sublime_Object.get())) continue;

            int cur = stack.getOrDefault(ModDataComponents.ASCENSION_STACKS.get(), 0);
            if (cur >= 10) continue;   // 满层不再涨

            stack.set(ModDataComponents.ASCENSION_STACKS.get(), cur + 1);
        }
    }

    // ===== 分型的螺旋 =====

    /** 队友移速修饰符的固定 ID（多件光环不叠加，只保留一份 10%） */
    private static final net.minecraft.resources.ResourceLocation SOMA_SPEED_ID =
            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(Chimera.MOD_ID, "soma_speed");

    /** 分型的螺旋：每 0.5 秒刷新 5 格内队友的 +10% 移速 */
    private void onSomatotypicalTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return;
        if (player.tickCount % 10 != 0) return;

        if (countCharmItems(player, Moditems.Somatotypical_Helix.get()) == 0) return;

        for (var ally : getAllies(player, 5.0)) {
            if (ally == player) continue;                       // 不含佩戴者
            if (ally.distanceToSqr(player) > 25.0) continue;

            var speedAttr = ally.getAttribute(
                    net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED);
            if (speedAttr == null) continue;

            speedAttr.removeModifier(SOMA_SPEED_ID);
            speedAttr.addTransientModifier(new AttributeModifier(
                    SOMA_SPEED_ID, 0.10, AttributeModifier.Operation.ADD_MULTIPLIED_BASE));

            // 记一个到期时刻，离开范围后由 cleanup 移除
            ally.getPersistentData().putLong("soma_speed_until", player.level().getGameTime() + 20);
            notifyAllyBenefit(player, ally);
        }
    }

    /** 分型的螺旋：光环断开后移除移速加成 */
    private void onSomatotypicalCleanup(net.neoforged.neoforge.event.tick.EntityTickEvent.Post event) {
        if (!(event.getEntity() instanceof net.minecraft.world.entity.LivingEntity entity)) return;
        if (entity.level().isClientSide()) return;
        if (entity.tickCount % 20 != 0) return;

        var data = entity.getPersistentData();
        long until = data.getLong("soma_speed_until");
        if (until <= 0) return;
        if (entity.level().getGameTime() <= until) return;

        var speedAttr = entity.getAttribute(
                net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED);
        if (speedAttr != null) {
            speedAttr.removeModifier(SOMA_SPEED_ID);
        }
        data.remove("soma_speed_until");
    }

    /** 分型的螺旋：佩戴者与 5 格内队友攻击时额外造成 120% 佩戴者攻击力伤害 */
    private void onSomatotypicalHit(net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent event) {
        var source = event.getSource();
        if (!(source.getEntity() instanceof net.minecraft.world.entity.LivingEntity attacker)) return;
        if (attacker == event.getEntity()) return;
        if (attacker.level().isClientSide()) return;

        for (Player owner : attacker.level().getEntitiesOfClass(Player.class, attacker.getBoundingBox().inflate(5.0))) {
            if (countCharmItems(owner, Moditems.Somatotypical_Helix.get()) == 0) continue;

            boolean self = attacker == owner;
            boolean ally = !self
                    && attacker.distanceToSqr(owner) <= 25.0
                    && isAllyAttacker(owner, attacker);
            if (!self && !ally) continue;

            float extra = (float) (owner.getAttributeValue(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE) * 1.20f);
            event.setAmount(event.getAmount() + extra);
            return;   // 多个佩戴者只取最近命中的那个
        }
    }

    // ===== 枪口以右 =====

    // 防止追加攻击再次触发爆发
    private static boolean shotLoadedBurstRunning = false;

    /** 增减【盲注】（0~10），返回最高值 */
    private int bumpBlindBet(Player player, int delta) {
        var curiosOpt = CuriosApi.getCuriosInventory(player);
        if (curiosOpt.isEmpty()) return 0;
        var handlerOpt = curiosOpt.get().getStacksHandler("charm");
        if (handlerOpt.isEmpty()) return 0;

        int max = 0;
        var stacks = handlerOpt.get().getStacks();
        for (int i = 0; i < stacks.getSlots(); i++) {
            var stack = stacks.getStackInSlot(i);
            if (!stack.is(Moditems.Shot_Loaded_Right.get())) continue;

            int cur = stack.getOrDefault(ModDataComponents.BLIND_BET_STACKS.get(), 0);
            cur = Math.max(0, Math.min(cur + delta, 10));
            stack.set(ModDataComponents.BLIND_BET_STACKS.get(), cur);
            max = Math.max(max, cur);
        }
        return max;
    }

    /** 枪口以右：每 15 秒给自身与 5 格内队友上【坚垣筹码】（同时发盾） */
    private void onShotLoadedAura(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return;
        if (player.tickCount % 300 != 0) return;   // 每 15 秒

        if (countCharmItems(player, Moditems.Shot_Loaded_Right.get()) == 0) return;

        grantFortifiedWager(player, 300);
        player.addEffect(new MobEffectInstance(ModEffects.FORTIFIED_WAGER, 300, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));

        for (var ally : getAllies(player, 5.0)) {
            if (ally == player) continue;
            if (ally.distanceToSqr(player) > 25.0) continue;

            grantFortifiedWager(ally, 300);
            ally.addEffect(new MobEffectInstance(ModEffects.FORTIFIED_WAGER, 300, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()), player);
        }
    }

    /** 枪口以右：拥有【坚垣筹码】时免疫负面效果，每挡掉一次 → 佩戴者 +1【盲注】 */
    private void onShotLoadedDebuffImmune(net.neoforged.neoforge.event.entity.living.MobEffectEvent.Applicable event) {
        var entity = event.getEntity();
        if (entity.level().isClientSide()) return;
        if (!entity.hasEffect(ModEffects.FORTIFIED_WAGER)) return;

        if (event.getEffectInstance().getEffect().value().getCategory()
                != net.minecraft.world.effect.MobEffectCategory.HARMFUL) return;

        // 挡掉这一次负面效果
        event.setResult(net.neoforged.neoforge.event.entity.living.MobEffectEvent.Applicable.Result.DO_NOT_APPLY);

        // 给"这个目标的佩戴者"各加 1 点【盲注】（自己或 5 格内的队友）
        for (Player owner : entity.level().getEntitiesOfClass(Player.class, entity.getBoundingBox().inflate(5.0))) {
            if (countCharmItems(owner, Moditems.Shot_Loaded_Right.get()) == 0) continue;

            boolean self = entity == owner;
            boolean ally = !self
                    && entity.distanceToSqr(owner) <= 25.0
                    && getAllies(owner, 5.0).contains(entity);
            if (!self && !ally) continue;

            bumpBlindBet(owner, 1);
        }
    }

    /** 枪口以右：自己或 5 格内队友受到攻击时 +1【盲注】 */
    private void onShotLoadedHurt(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        var hurt = event.getEntity();
        if (hurt.level().isClientSide()) return;
        if (event.getOriginalDamage() <= 0) return;

        for (Player owner : hurt.level().getEntitiesOfClass(Player.class, hurt.getBoundingBox().inflate(5.0))) {
            if (countCharmItems(owner, Moditems.Shot_Loaded_Right.get()) == 0) continue;

            boolean self = hurt == owner;
            boolean ally = !self
                    && hurt.distanceToSqr(owner) <= 25.0
                    && isAllyAttacker(owner, hurt);
            if (!self && !ally) continue;

            bumpBlindBet(owner, 1);
        }
    }

    /** 枪口以右：【盲注】>=7 时，下一次攻击消耗 7 点打出 7 段追加攻击 */
    private void onShotLoadedAttack(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        var source = event.getSource();
        if (!(source.getEntity() instanceof Player player)) return;
        if (source.getEntity() == event.getEntity()) return;
        if (!(event.getEntity() instanceof net.minecraft.world.entity.LivingEntity target)) return;
        if (player.level().isClientSide()) return;
        if (shotLoadedBurstRunning) return;

        if (countCharmItems(player, Moditems.Shot_Loaded_Right.get()) == 0) return;
        if (bumpBlindBet(player, 0) < 7) return;   // 不足 7 点不触发

        bumpBlindBet(player, -7);

        // 每段 = 佩戴者 25% 护甲值（过护甲）
        float perHit = (float) player.getAttributeValue(
                net.minecraft.world.entity.ai.attributes.Attributes.ARMOR) * 0.25f;

        shotLoadedBurstRunning = true;
        try {
            for (int i = 0; i < 7; i++) {
                if (!target.isAlive()) break;
                hurtThroughArmor(target, perHit, player);
            }
        } finally {
            shotLoadedBurstRunning = false;
        }
    }

    /** 弑神登神弹体 */
    private static final java.util.List<GodslayerShot> GODSLAYER_SHOTS = new java.util.ArrayList<>();

    private static class GodslayerShot {
        final ServerLevel level;
        final java.util.UUID owner;
        net.minecraft.world.phys.Vec3 pos;
        final net.minecraft.world.phys.Vec3 dir;
        int life;

        GodslayerShot(ServerLevel level, java.util.UUID owner,
                      net.minecraft.world.phys.Vec3 pos, net.minecraft.world.phys.Vec3 dir) {
            this.level = level;
            this.owner = owner;
            this.pos = pos;
            this.dir = dir;
        }
    }

    /** 发放【坚垣筹码】护盾：护甲值 × 24% + 32，持续 ticks 刻 */
    public static void grantFortifiedWager(net.minecraft.world.entity.LivingEntity entity, int ticks) {
        if (entity.level().isClientSide()) return;

        float armor = (float) entity.getAttributeValue(
                net.minecraft.world.entity.ai.attributes.Attributes.ARMOR);
        float amount = armor * 0.24f + 32.0f;

        // 原版伤害吸收 4 点一档：取能装下 amount 的最小档位
        int shieldAmp = Math.max(0, (int) Math.ceil(amount / 4.0f) - 1);

        entity.addEffect(new MobEffectInstance(
                net.minecraft.world.effect.MobEffects.ABSORPTION, ticks, shieldAmp, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));

        // 修正成精确数值；已有更高护盾则保留
        entity.setAbsorptionAmount(Math.max(entity.getAbsorptionAmount(), amount));
    }

    /** 我思故我在：攻击时按「40% + 目标每个负面效果 +20%」的概率追加一击（270% 攻击力，过护甲） */
    private void onCogitoHit(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        var source = event.getSource();
        if (!(source.getEntity() instanceof Player player)) return;
        if (source.getEntity() == event.getEntity()) return;
        if (!(event.getEntity() instanceof net.minecraft.world.entity.LivingEntity target)) return;
        if (target.isDeadOrDying()) return;
        if (player.level().isClientSide()) return;

        if (countCharmItems(player, Moditems.Cogito_Ergo_Sum.get()) == 0) return;

        // 统计目标身上的负面效果数量
        int debuffs = 0;
        for (var inst : target.getActiveEffects()) {
            if (inst.getEffect().value().getCategory()
                    == net.minecraft.world.effect.MobEffectCategory.HARMFUL) {
                debuffs++;
            }
        }

        float chance = 0.40f + 0.20f * debuffs;

        if (player.getRandom().nextFloat() >= chance) return;

        float damage = (float) player.getAttributeValue(
                net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE) * 2.70f;
        hurtThroughArmor(target, damage, player);
    }

    /** 幻相：受到的伤害提高 4% × 等级 */
    private void onFigmentHurt(net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent event) {
        var entity = event.getEntity();
        if (entity.level().isClientSide()) return;

        MobEffectInstance inst = entity.getEffect(ModEffects.FIGMENT);
        if (inst == null) return;

        int level = inst.getAmplifier() + 1;   // I 级 = 1，II 级 = 2……
        event.setAmount(event.getAmount() * (1.0f + 0.04f * level));
    }

    /** 叙述性诡计：饥饿值/饱食度下降 → 给周围非友方生物上【幻相】 */
    private void onRedHerringHungerWatch(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return;

        var food = player.getFoodData();
        int curFood = food.getFoodLevel();
        float curSat = food.getSaturationLevel();

        var data = player.getPersistentData();
        boolean tracked = data.getBoolean("rh_tracked");
        int lastFood = data.getInt("rh_food");
        float lastSat = data.getFloat("rh_sat");

        // 记录本 tick 的数值
        data.putBoolean("rh_tracked", true);
        data.putInt("rh_food", curFood);
        data.putFloat("rh_sat", curSat);

        if (!tracked) return;   // 第一次只记录基准

        // 饥饿值和饱和度下降的点数都算（饱和度是小数，靠累加器凑整）
        float loss = (lastFood - curFood) + Math.max(0.0f, lastSat - curSat);
        if (loss <= 0.0f) return;

        float accum = data.getFloat("rh_accum") + loss;
        int points = (int) accum;
        if (points <= 0) {
            data.putFloat("rh_accum", accum);
            return;
        }
        data.putFloat("rh_accum", accum - points);

        // 自己戴 or 5 格内有佩戴者
        for (Player owner : player.level().getEntitiesOfClass(
                Player.class, player.getBoundingBox().inflate(5.0))) {
            if (countCharmItems(owner, Moditems.Red_Herring.get()) == 0) continue;

            boolean self = player == owner;
            boolean ally = !self
                    && player.distanceToSqr(owner) <= 25.0
                    && getAllies(owner, 5.0).contains(player);
            if (!self && !ally) continue;

            // 给佩戴者 5 格内的非友方生物上【幻相】
            for (var target : owner.level().getEntitiesOfClass(
                    net.minecraft.world.entity.LivingEntity.class, owner.getBoundingBox().inflate(5.0))) {
                if (!target.isAlive()) continue;
                if (target.distanceToSqr(owner) > 25.0) continue;
                if (!isAoeTargetValid(owner, target)) continue;

                // 在目标现有等级上叠加：每降低 1 点 +1 级，最多 III
                MobEffectInstance cur = target.getEffect(ModEffects.FIGMENT);
                int curLevel = cur == null ? 0 : cur.getAmplifier() + 1;
                int newLevel = Math.min(curLevel + points, 3);

                target.addEffect(new MobEffectInstance(ModEffects.FIGMENT, 200, newLevel - 1, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));
            }
        }
    }

    /** 记录"需要施加者"的效果来源（风化 / 奥迹 / 生息）；指令赋予或自己给自己 → 清空 */
    private void onSourcedEffectAdded(net.neoforged.neoforge.event.entity.living.MobEffectEvent.Added event) {
        var holder = event.getEffectInstance().getEffect();

        String key;
        if (holder.value() == ModEffects.WIND_SHEAR.value()) {
            key = "wind_shear_source";
        } else if (holder.value() == ModEffects.ARCANA.value()) {
            key = "arcana_source";
        } else if (holder.value() == ModEffects.INVIGORATION.value()) {
            key = "invigoration_source";
        } else if (holder.value() == ModEffects.STANDOFF.value()) {
            key = "standoff_owner";
        } else if (holder.value() == ModEffects.SIREN_SONG.value()) {
            key = "siren_owner";
        } else if (holder.value() == ModEffects.MILITARY_MERIT.value()
                || holder.value() == ModEffects.PEERAGE.value()) {
            key = "imperator_owner";
        } else if (holder.value() == ModEffects.COMRADE.value()) {
            key = "comrade_owner";
        } else if (holder.value() == ModEffects.DANCE_PARTNER.value()) {
            key = "dance_owner";
        } else {
            return;
        }

        var target = event.getEntity();
        if (target.level().isClientSide()) return;

        var source = event.getEffectSource();
        if (source == null || source == target) {
            target.getPersistentData().remove(key);
            return;
        }

        target.getPersistentData().putUUID(key, source.getUUID());
    }

    /** 无端命运的机杼：目标身上有持续伤害时，攻击有 65% 概率施加/提升【奥迹】 */
    private void onLoomOfFatesHit(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        var source = event.getSource();
        if (!(source.getEntity() instanceof Player player)) return;
        if (source.getEntity() == event.getEntity()) return;
        if (!(event.getEntity() instanceof net.minecraft.world.entity.LivingEntity target)) return;
        if (target.isDeadOrDying()) return;
        if (player.level().isClientSide()) return;

        if (countCharmItems(player, Moditems.Loom_Of_Fates_Caprice.get()) == 0) return;

        // 目标身上必须有"持续伤害"（【奥迹】本身也算，所以能自我续层）
        if (!ModEffects.hasDot(target)) return;

        // 65% 概率
        if (player.getRandom().nextFloat() >= 0.65f) return;

        // 取"最长的非奥迹 DoT"时长作为施加时长
        int duration = 0;
        for (var inst : target.getActiveEffects()) {
            if (!ModEffects.isDot(inst.getEffect())) continue;
            if (inst.getEffect().value() == ModEffects.ARCANA.value()) continue;
            duration = Math.max(duration, inst.getDuration());
        }

        MobEffectInstance arcana = target.getEffect(ModEffects.ARCANA);

        int newLevel;
        int newDuration;

        if (arcana != null) {
            // 已存在：等级 +1（上限 50），时长取较长者
            int curLevel = Math.min(arcana.getAmplifier() + 1, 50);
            newLevel = Math.min(curLevel + 1, 50);
            newDuration = Math.max(arcana.getDuration(), duration);
        } else {
            // 不存在：给 1 级，时长按最长的 DoT
            newLevel = 1;
            newDuration = duration > 0 ? duration : 200;
        }

        // 必须带施加者，否则【奥迹】不会掉血（和风化同款要求）
        target.addEffect(new MobEffectInstance(
                ModEffects.ARCANA, newDuration, newLevel - 1, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()), player);
    }

    /** 集真赤：每级使造成的伤害提高 20% */
    private void onCrimsonKnotDamage(net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent event) {
        if (event.getEntity().level().isClientSide()) return;

        // 造成伤害的一方（玩家、生物、弹射物射手）
        if (!(event.getSource().getEntity() instanceof net.minecraft.world.entity.LivingEntity attacker)) return;

        MobEffectInstance inst = attacker.getEffect(ModEffects.CRIMSON_KNOT);
        if (inst == null) return;

        int level = inst.getAmplifier() + 1;
        event.setAmount(event.getAmount() * (1.0f + 0.20f * level));
    }

    // ===== 红叶时雨，万倾一空 =====

    /** 通用：对某件饰品的某个整数组件做增减，返回所有实例中的最大值 */
    private static int bumpItemInt(Player player, net.minecraft.world.item.Item item,
                            net.minecraft.core.component.DataComponentType<Integer> comp,
                            int delta, int max) {
        var curiosOpt = CuriosApi.getCuriosInventory(player);
        if (curiosOpt.isEmpty()) return 0;
        var handlerOpt = curiosOpt.get().getStacksHandler("charm");
        if (handlerOpt.isEmpty()) return 0;

        int result = 0;
        var stacks = handlerOpt.get().getStacks();
        for (int i = 0; i < stacks.getSlots(); i++) {
            var stack = stacks.getStackInSlot(i);
            if (!stack.is(item)) continue;

            int cur = stack.getOrDefault(comp, 0);
            cur = Math.max(0, Math.min(cur + delta, max));
            stack.set(comp, cur);
            result = Math.max(result, cur);
        }
        return result;
    }

    /** 红叶时雨：攻击叠层 / 满层引爆 / 强化攻击 */
    private void onAtopRainleafHit(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        var source = event.getSource();
        if (!(source.getEntity() instanceof Player player)) return;
        if (source.getEntity() == event.getEntity()) return;
        if (!(event.getEntity() instanceof net.minecraft.world.entity.LivingEntity target)) return;
        if (target.isDeadOrDying()) return;
        if (player.level().isClientSide()) return;

        var item = Moditems.Atop_Rainleaf_Hangs_Oneness.get();
        if (countCharmItems(player, item) == 0) return;

        var dreamComp = ModDataComponents.REMNANT_DREAM_STACKS.get();
        var knotComp = ModDataComponents.CRIMSON_KNOT_STACKS.get();
        var chargeComp = ModDataComponents.EMPOWERED_CHARGES.get();

        float attack = (float) player.getAttributeValue(
                net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE);

        // 1. 有强化攻击充能 → 消耗 1 层，打出强化攻击
        if (bumpItemInt(player, item, chargeComp, 0, 4) > 0) {
            bumpItemInt(player, item, chargeComp, -1, 4);

            // 1.1 目标：370% 攻击力，无视 20% 护甲
            hurtThroughArmorWithPen(target, attack * 3.7f, 0.20f, player);

            // 1.2 目标 5 格球形范围：300% 攻击力（排除目标、玩家、驯服生物）
            if (player.level() instanceof ServerLevel serverLevel) {
                double cx = target.getX();
                double cy = target.getY();
                double cz = target.getZ();

                for (var other : serverLevel.getEntitiesOfClass(
                        net.minecraft.world.entity.LivingEntity.class,
                        new net.minecraft.world.phys.AABB(cx - 5, cy - 5, cz - 5, cx + 5, cy + 5, cz + 5))) {
                    if (!other.isAlive()) continue;
                    if (other == target || other == player) continue;
                    if (other.distanceToSqr(cx, cy, cz) > 25.0) continue;
                    if (other instanceof Player) continue;
                    if (other instanceof net.minecraft.world.entity.OwnableEntity ownable
                            && ownable.getOwner() != null) continue;

                    hurtThroughArmorWithPen(other, attack * 3.0f, 0.20f, player);
                }

                // 1.3 灰红粒子（球体内）
                serverLevel.sendParticles(
                        new DustParticleOptions(new Vector3f(0.75f, 0.75f, 0.75f), 1.2f),
                        cx, cy + 1.0, cz, 120, 5.0, 3.0, 5.0, 0.02);
                serverLevel.sendParticles(
                        new DustParticleOptions(new Vector3f(0.8f, 0.1f, 0.1f), 1.2f),
                        cx, cy + 1.0, cz, 120, 5.0, 3.0, 5.0, 0.02);
            }
        }

        // 2. 叠层：残梦 +1（上限 9）、集真赤 +1（上限 3）；目标有负面再 +1
        bumpItemInt(player, item, dreamComp, 1, 9);
        bumpItemInt(player, item, knotComp, 1, 3);

        boolean hasDebuff = false;
        for (var inst : target.getActiveEffects()) {
            if (inst.getEffect().value().getCategory()
                    == net.minecraft.world.effect.MobEffectCategory.HARMFUL) {
                hasDebuff = true;
                break;
            }
        }
        if (hasDebuff) {
            bumpItemInt(player, item, knotComp, 1, 3);
        }

        // 3. 残梦满 9 → 全部引爆
        if (bumpItemInt(player, item, dreamComp, 0, 9) >= 9) {
            int knotStacks = bumpItemInt(player, item, knotComp, 0, 3);

            bumpItemInt(player, item, dreamComp, -9, 9);              // 清空残梦
            if (knotStacks > 0) {
                bumpItemInt(player, item, knotComp, -knotStacks, 3);  // 清空集真赤
                player.addEffect(new MobEffectInstance(
                        ModEffects.CRIMSON_KNOT, 400, knotStacks - 1, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));
            }

            // 4 次强化攻击（直接设为 4）
            bumpItemInt(player, item, chargeComp, 4, 4);
        }
    }

    /** 红叶时雨：有强化攻击时，身边漂浮红灰粒子 */
    private void onAtopRainleafTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return;
        if (player.tickCount % 4 != 0) return;

        var item = Moditems.Atop_Rainleaf_Hangs_Oneness.get();
        if (countCharmItems(player, item) == 0) return;

        var chargeComp = ModDataComponents.EMPOWERED_CHARGES.get();
        if (bumpItemInt(player, item, chargeComp, 0, 4) <= 0) return;

        if (!(player.level() instanceof ServerLevel serverLevel)) return;

        serverLevel.sendParticles(
                new DustParticleOptions(new Vector3f(0.8f, 0.15f, 0.15f), 0.8f),
                player.getX(), player.getY() + 1.0, player.getZ(),
                2, 0.5, 0.6, 0.5, 0.01);
        serverLevel.sendParticles(
                new DustParticleOptions(new Vector3f(0.7f, 0.7f, 0.7f), 0.8f),
                player.getX(), player.getY() + 1.0, player.getZ(),
                2, 0.5, 0.6, 0.5, 0.01);
    }

    /** 调性合颂：佩戴者或 5 格内队友攻击目标后，佩戴者回 2 点饥饿值与饱食度 */
    private void onTonalResonanceAllyHit(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        var source = event.getSource();
        if (!(source.getEntity() instanceof net.minecraft.world.entity.LivingEntity attacker)) return;
        if (source.getEntity() == event.getEntity()) return;
        if (attacker.level().isClientSide()) return;

        for (Player owner : attacker.level().getEntitiesOfClass(
                Player.class, attacker.getBoundingBox().inflate(5.0))) {
            if (countCharmItems(owner, Moditems.Tonal_Resonance.get()) == 0) continue;

            boolean self = attacker == owner;
            boolean ally = !self
                    && attacker.distanceToSqr(owner) <= 25.0
                    && isAllyAttacker(owner, attacker);
            if (!self && !ally) continue;

            restoreFood(owner, 2);
        }
    }

    /** 完全燃烧：佩戴者的攻击无视目标 50% 护甲，且该伤害提高 20% */
    private void onCompleteCombustionArmorPen(net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent event) {
        if (event.getSource().is(net.minecraft.tags.DamageTypeTags.BYPASSES_ARMOR)) return;   // 真实伤害不需要穿透补偿
        var target = event.getEntity();
        if (target.level().isClientSide()) return;

        if (!(event.getSource().getEntity() instanceof net.minecraft.world.entity.LivingEntity attacker)) return;
        if (attacker == target) return;
        if (!attacker.hasEffect(ModEffects.COMPLETE_COMBUSTION)) return;

        float fullArmor = (float) target.getAttributeValue(
                net.minecraft.world.entity.ai.attributes.Attributes.ARMOR);
        if (fullArmor <= 0) return;

        float toughness = (float) target.getAttributeValue(
                net.minecraft.world.entity.ai.attributes.Attributes.ARMOR_TOUGHNESS);

        // 1. 按"50% 护甲"算出应有的伤害，再 ×1.2
        float afterHalfArmor = net.minecraft.world.damagesource.CombatRules.getDamageAfterAbsorb(
                target, event.getAmount(), event.getSource(), fullArmor * 0.5f, toughness);
        float wanted = afterHalfArmor * 1.2f;

        // 2. 反解出"按完整护甲"需要传入多少，才能得到 wanted
        float needed = solveOriginalDamage(target, event.getSource(), wanted, fullArmor, toughness);
        event.setAmount(Math.max(needed, 0.0f));
    }

    /** 完全燃烧：攻击强化（回血 + 灼烧 + 200% 伤害 + 2 格溅射 100%） */
    private void onCompleteCombustionAttack(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        var source = event.getSource();
        if (!(source.getEntity() instanceof Player player)) return;
        if (source.getEntity() == event.getEntity()) return;
        if (!(event.getEntity() instanceof net.minecraft.world.entity.LivingEntity target)) return;
        if (target.isDeadOrDying()) return;
        if (player.level().isClientSide()) return;

        if (!player.hasEffect(ModEffects.COMPLETE_COMBUSTION)) return;

        float attack = (float) player.getAttributeValue(
                net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE);

        // 1. 回复自身 25% 生命上限
        player.heal(player.getMaxHealth() * 0.25f);

        // 2. 目标获得 10 秒【灼烧】
        target.addEffect(new MobEffectInstance(ModEffects.BURN, 200, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()), player);

        // 3. 对目标 200% 攻击力（无视 50% 护甲）
        hurtThroughArmorWithPen(target, attack * 2.0f, 0.50f, player);

        // 4. 目标 2 格内非友方 100% 攻击力
        if (target.level() instanceof ServerLevel serverLevel) {
            for (var other : serverLevel.getEntitiesOfClass(
                    net.minecraft.world.entity.LivingEntity.class,
                    target.getBoundingBox().inflate(2.0))) {
                if (!other.isAlive()) continue;
                if (other == target || other == player) continue;
                if (other.distanceToSqr(target) > 4.0) continue;
                if (other instanceof Player) continue;
                if (other instanceof net.minecraft.world.entity.OwnableEntity ownable
                        && ownable.getOwner() != null) continue;

                hurtThroughArmorWithPen(other, attack * 1.0f, 0.50f, player);

                // 溅射目标身上也冒火焰
                serverLevel.sendParticles(net.minecraft.core.particles.ParticleTypes.FLAME,
                        other.getX(), other.getY() + other.getBbHeight() * 0.5, other.getZ(),
                        12, 0.3, 0.4, 0.3, 0.02);
            }

            // 目标身上的火焰粒子
            serverLevel.sendParticles(net.minecraft.core.particles.ParticleTypes.FLAME,
                    target.getX(), target.getY() + target.getBbHeight() * 0.5, target.getZ(),
                    25, 0.3, 0.5, 0.3, 0.03);
            serverLevel.sendParticles(net.minecraft.core.particles.ParticleTypes.LAVA,
                    target.getX(), target.getY() + target.getBbHeight() * 0.5, target.getZ(),
                    6, 0.2, 0.3, 0.2, 0.0);
        }
    }

    /** 茧式源火中枢：饥饿值驱动【完全燃烧】状态 + 饥饿值下限 + 满饥饿清负面 */
    private void onChrysalidTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return;
        if (player.tickCount % 20 != 0) return;   // 每秒一次
        if (countCharmItems(player, Moditems.Chrysalid_Pyronexus.get()) == 0) return;

        var food = player.getFoodData();
        int hunger = food.getFoodLevel();

        // 1. 饥饿 >= 70%（14 点）→ 进入完全燃烧；否则移除
        if (hunger >= 14) {
            player.addEffect(new MobEffectInstance(ModEffects.COMPLETE_COMBUSTION, 40, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));
        } else if (player.hasEffect(ModEffects.COMPLETE_COMBUSTION)) {
            player.removeEffect(ModEffects.COMPLETE_COMBUSTION);
        }

        // 2. 燃烧中每秒消耗：先饱和，再饥饿
        if (player.hasEffect(ModEffects.COMPLETE_COMBUSTION)) {
            float sat = food.getSaturationLevel();
            if (sat > 0.0f) {
                food.setSaturation(Math.max(0.0f, sat - 1.0f));
            } else {
                hunger = Math.max(0, hunger - 1);
                food.setFoodLevel(hunger);
            }
        }

        // 3. 饥饿值永不低于 50%（10 点）
        if (hunger < 10) {
            food.setFoodLevel(10);
            hunger = 10;
        }

        // 4. 饥饿满 → 解除所有负面效果
        if (hunger >= 20) {
            for (var inst : new java.util.ArrayList<>(player.getActiveEffects())) {
                if (inst.getEffect().value().getCategory()
                        == net.minecraft.world.effect.MobEffectCategory.HARMFUL) {
                    player.removeEffect(inst.getEffect());
                }
            }
        }
    }

    /** 茧式源火中枢：生命越低减伤越高（20% 血时满 40%），燃烧中恒为 40% */
    private void onChrysalidHurt(net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent event) {
        var entity = event.getEntity();
        if (!(entity instanceof Player player)) return;
        if (player.level().isClientSide()) return;
        if (countCharmItems(player, Moditems.Chrysalid_Pyronexus.get()) == 0) return;

        float maxHealth = player.getMaxHealth();
        if (maxHealth <= 0) return;

        float ratio = Math.max(0.0f, Math.min(1.0f, player.getHealth() / maxHealth));

        float reduction;
        if (player.hasEffect(ModEffects.COMPLETE_COMBUSTION)) {
            reduction = 0.40f;                                  // 燃烧中：恒定 40%
        } else {
            // 100% 血 → 0%；20% 血及以下 → 40%；中间线性
            reduction = 0.40f * (1.0f - (ratio - 0.20f) / 0.80f);
            reduction = Math.max(0.0f, Math.min(0.40f, reduction));
        }

        event.setAmount(event.getAmount() * (1.0f - reduction));
    }

    // ===== 剔烁之牙 =====

    /** 由客户端网络包调用：把准星上的生物指定为收债人 */
    public static void setDebtCollector(Player player, int entityId) {
        if (!(player.level() instanceof ServerLevel serverLevel)) return;
        if (countCharmItems(player, Moditems.Fang_Of_Flare_Flaying.get()) == 0) return;

        var target = serverLevel.getEntity(entityId);
        if (!(target instanceof net.minecraft.world.entity.LivingEntity living)) return;
        if (living == player) return;
        // 玩家/队友也可以被指定为收债人

        // 记录到双方的持久化数据
        player.getPersistentData().putUUID("fang_collector", living.getUUID());
        living.getPersistentData().putUUID("fang_owner", player.getUUID());

        // 收债人标记（移速 +30%）
        living.addEffect(new MobEffectInstance(ModEffects.DEBT_COLLECTOR, 400, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()), player);

        // 指定成功：紫色粒子 + 叮
        serverLevel.sendParticles(
                new net.minecraft.core.particles.DustParticleOptions(
                        new org.joml.Vector3f(0.6f, 0.2f, 0.85f), 1.2f),
                living.getX(), living.getY() + living.getBbHeight() * 0.5, living.getZ(),
                40, 0.5, 0.8, 0.5, 0.05);

        serverLevel.playSound(null,
                living.getX(), living.getY(), living.getZ(),
                net.minecraft.sounds.SoundEvents.EXPERIENCE_ORB_PICKUP,
                net.minecraft.sounds.SoundSource.PLAYERS, 1.0F, 1.0F);

        // 把名字写进饰品，供 tooltip 显示
        var item = Moditems.Fang_Of_Flare_Flaying.get();
        var comp = ModDataComponents.COLLECTOR_NAME.get();
        var curiosOpt = CuriosApi.getCuriosInventory(player);
        if (curiosOpt.isEmpty()) return;
        var handlerOpt = curiosOpt.get().getStacksHandler("charm");
        if (handlerOpt.isEmpty()) return;

        var stacks = handlerOpt.get().getStacks();
        for (int i = 0; i < stacks.getSlots(); i++) {
            var stack = stacks.getStackInSlot(i);
            if (stack.is(item)) {
                stack.set(comp, living.getName().getString());
            }
        }
    }

    /** 剔烁之牙：刷新收债人标记 + 校验 */
    private void onFangTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return;
        if (player.tickCount % 20 != 0) return;
        if (countCharmItems(player, Moditems.Fang_Of_Flare_Flaying.get()) == 0) return;

        var data = player.getPersistentData();
        if (!data.hasUUID("fang_collector")) return;

        if (!(player.level() instanceof ServerLevel serverLevel)) return;
        var collector = serverLevel.getEntity(data.getUUID("fang_collector"));

        if (!(collector instanceof net.minecraft.world.entity.LivingEntity living) || !living.isAlive()) {
            // 收债人已死/消失 → 清空显示
            data.remove("fang_collector");
            var comp = ModDataComponents.COLLECTOR_NAME.get();
            var curiosOpt = CuriosApi.getCuriosInventory(player);
            if (curiosOpt.isEmpty()) return;
            var handlerOpt = curiosOpt.get().getStacksHandler("charm");
            if (handlerOpt.isEmpty()) return;
            var stacks = handlerOpt.get().getStacks();
            for (int i = 0; i < stacks.getSlots(); i++) {
                var stack = stacks.getStackInSlot(i);
                if (stack.is(Moditems.Fang_Of_Flare_Flaying.get())) stack.set(comp, "无");
            }
            return;
        }

        living.addEffect(new MobEffectInstance(ModEffects.DEBT_COLLECTOR, 40, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()), player);
    }

    /** 剔烁之牙：充能 / 收债人附伤扣血 / 满充能发动追加攻击 + 当品 */
    private void onFangAttack(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        var source = event.getSource();
        if (!(source.getEntity() instanceof net.minecraft.world.entity.LivingEntity attacker)) return;
        if (attacker == event.getEntity()) return;
        if (!(event.getEntity() instanceof net.minecraft.world.entity.LivingEntity target)) return;
        if (target.isDeadOrDying()) return;
        if (attacker.level().isClientSide()) return;

        var item = Moditems.Fang_Of_Flare_Flaying.get();
        var chargeComp = ModDataComponents.FANG_CHARGES.get();
        var pledgeComp = ModDataComponents.PLEDGE_STACKS.get();

        Player owner = null;

        if (attacker instanceof Player p && countCharmItems(p, item) > 0) {
            owner = p;
        } else {
            var ad = attacker.getPersistentData();
            if (ad.hasUUID("fang_owner") && attacker.level() instanceof ServerLevel sl
                    && sl.getPlayerByUUID(ad.getUUID("fang_owner")) instanceof Player p
                    && countCharmItems(p, item) > 0) {
                owner = p;

                // 收债人附伤：25% 佩戴者攻击力
                float ownerAtk = (float) owner.getAttributeValue(
                        net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE);
                hurtThroughArmor(target, ownerAtk * 0.25f, owner);

                // 收债人自身消耗 2% 生命上限
                float cost = attacker.getMaxHealth() * 0.02f;

                if (attacker instanceof Player) {
                    // 玩家收债人：走正常伤害流程（过护甲/减伤/伤害吸收），且不会低于 1 点
                    float safe = Math.max(0.0f, attacker.getHealth() - 1.0f);
                    float dmg = Math.min(cost, safe);
                    if (dmg > 0.0f) {
                        attacker.invulnerableTime = 0;
                        attacker.hurt(
                                attacker.damageSources().source(
                                        net.minecraft.world.damagesource.DamageTypes.MOB_ATTACK),
                                dmg);
                    }
                } else {
                    // 生物收债人：直接扣血（最低留 1 点）
                    attacker.setHealth(Math.max(1.0f, attacker.getHealth() - cost));
                }
            }
        }

        if (owner == null) return;

        // 充能 +1（上限 8）
        int charges = bumpItemInt(owner, item, chargeComp, 1, 8);
        if (charges < 8) return;

        // 满 8 → 消耗 8，发动追加攻击
        bumpItemInt(owner, item, chargeComp, -8, 8);

        float atk = (float) owner.getAttributeValue(
                net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE);

        // 主目标 120%
        hurtThroughArmor(target, atk * 1.2f, owner);

        // 5 格内非友方 120% + 紫色粒子
        if (owner.level() instanceof ServerLevel serverLevel) {
            double cx = target.getX();
            double cy = target.getY();
            double cz = target.getZ();

            for (var other : serverLevel.getEntitiesOfClass(
                    net.minecraft.world.entity.LivingEntity.class,
                    new net.minecraft.world.phys.AABB(cx - 5, cy - 5, cz - 5, cx + 5, cy + 5, cz + 5))) {
                if (!other.isAlive()) continue;
                if (other == target || other == owner) continue;
                if (other.distanceToSqr(cx, cy, cz) > 25.0) continue;
                if (other instanceof Player) continue;
                if (other instanceof net.minecraft.world.entity.OwnableEntity ownable
                        && ownable.getOwner() != null) continue;

                hurtThroughArmor(other, atk * 1.2f, owner);
            }

            serverLevel.sendParticles(
                    new net.minecraft.core.particles.DustParticleOptions(
                            new org.joml.Vector3f(0.6f, 0.2f, 0.85f), 1.2f),
                    cx, cy + 1.0, cz, 100, 5.0, 3.0, 5.0, 0.03);
        }

        // 当品 +5（上限 50）
        bumpItemInt(owner, item, pledgeComp, 5, 50);
    }

    // ===== 轮中五豆 =====

    /** 轮中五豆：施加【绝命对峙】+ 220% 追伤 + 击杀叠【优势口袋】 */
    private void onFivePeasHit(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        var source = event.getSource();
        if (!(source.getEntity() instanceof Player player)) return;
        if (source.getEntity() == event.getEntity()) return;
        if (!(event.getEntity() instanceof net.minecraft.world.entity.LivingEntity target)) return;
        if (player.level().isClientSide()) return;

        var item = Moditems.Five_Peas_In_A_Pod.get();
        if (countCharmItems(player, item) == 0) return;

        var data = player.getPersistentData();
        var stacksComp = ModDataComponents.UPPER_HAND_STACKS.get();

        // 1. 先把【绝命对峙】从上一个目标身上移除
        if (data.hasUUID("standoff_current")) {
            var oldId = data.getUUID("standoff_current");
            if (!oldId.equals(target.getUUID())
                    && player.level() instanceof ServerLevel sl
                    && sl.getEntity(oldId) instanceof net.minecraft.world.entity.LivingEntity old
                    && old.hasEffect(ModEffects.STANDOFF)) {
                old.removeEffect(ModEffects.STANDOFF);
            }
        }

        // 2. 给当前目标挂上（30 秒，命中即刷新）
        boolean had = target.hasEffect(ModEffects.STANDOFF);
        target.addEffect(new MobEffectInstance(ModEffects.STANDOFF, 200, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()), player);
        data.putUUID("standoff_current", target.getUUID());

        // 3. 目标已经死了 → 直接算击杀
        if (target.isDeadOrDying()) {
            bumpItemInt(player, item, stacksComp, 1, 3);
            data.remove("standoff_current");
            return;
        }

        // 4. 追伤：220% + 层数加成，护甲穿透 = 40% × 层数（上限 100%）
        int stacks = bumpItemInt(player, item, stacksComp, 0, 3);
        float atk = (float) player.getAttributeValue(
                net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE);

        float extra = 2.2f;                                  // 220%
        if (stacks == 1) extra += 0.70f;
        else if (stacks == 2) extra += 1.20f;
        else if (stacks >= 3) extra += 1.70f;

        float pen = Math.min(0.40f * stacks, 1.0f);

        hurtThroughArmorWithPen(target, atk * extra, pen, player);

        // 5. 被这次追伤打死 → +1 层
        if (target.isDeadOrDying()) {
            bumpItemInt(player, item, stacksComp, 1, 3);
            data.remove("standoff_current");
        }

        // 顺便：之前没对峙、现在第一次挂上，给个提示音（可选）
        if (!had) {
            if (player.level() instanceof ServerLevel serverLevel) {
                serverLevel.playSound(null, target.getX(), target.getY(), target.getZ(),
                        net.minecraft.sounds.SoundEvents.EXPERIENCE_ORB_PICKUP,
                        net.minecraft.sounds.SoundSource.PLAYERS, 0.8F, 0.8F);
            }
        }
    }

    /** 轮中五豆：让持有【绝命对峙】的怪物只盯着佩戴者 */
    private void onFivePeasTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return;
        if (player.tickCount % 20 != 0) return;
        if (countCharmItems(player, Moditems.Five_Peas_In_A_Pod.get()) == 0) return;

        var data = player.getPersistentData();
        if (!data.hasUUID("standoff_current")) return;
        if (!(player.level() instanceof ServerLevel serverLevel)) return;

        var entity = serverLevel.getEntity(data.getUUID("standoff_current"));
        if (!(entity instanceof net.minecraft.world.entity.Mob mob) || !mob.isAlive()
                || !mob.hasEffect(ModEffects.STANDOFF)) {
            data.remove("standoff_current");
            return;
        }

        // 只强制锁敌，不续期（10 秒后自然消失）
        mob.setTarget(player);
        mob.setLastHurtByMob(player);
    }

    /** 轮中五豆：持有【绝命对峙】的目标对佩戴者伤害 +30% */
    private void onStandoffHurtWearer(net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent event) {
        var victim = event.getEntity();
        if (victim.level().isClientSide()) return;

        if (!(event.getSource().getEntity() instanceof net.minecraft.world.entity.LivingEntity attacker)) return;
        if (!attacker.hasEffect(ModEffects.STANDOFF)) return;

        // 只有"打的是它的施加者"才加成
        var ad = attacker.getPersistentData();
        if (!ad.hasUUID("standoff_owner") || !ad.getUUID("standoff_owner").equals(victim.getUUID())) return;

        event.setAmount(event.getAmount() * 1.30f);
    }

    /** 忍·科学·堪忍袋：攒充能 → 3 段强化攻击 */
    private void onNinjaGaugeHit(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        var source = event.getSource();
        if (!(source.getEntity() instanceof Player player)) return;
        if (source.getEntity() == event.getEntity()) return;
        if (!(event.getEntity() instanceof net.minecraft.world.entity.LivingEntity target)) return;
        if (player.level().isClientSide()) return;

        var item = Moditems.Ninja_Tech_Endurance_Gauge.get();
        if (countCharmItems(player, item) == 0) return;
        if (!(player.level() instanceof ServerLevel serverLevel)) return;

        var chargeComp = ModDataComponents.NINJA_CHARGES.get();
        var empComp = ModDataComponents.NINJA_EMPOWERED.get();

        float atk = (float) player.getAttributeValue(
                net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE);

        // ===== 1. 有强化攻击 → 消耗 1 次并结算这一段 =====
        int empowered = bumpItemInt(player, item, empComp, 0, 3);
        if (empowered > 0) {
            bumpItemInt(player, item, empComp, -1, 3);
            int stage = 4 - empowered;   // 3 次 → 第1段；2 次 → 第2段；1 次 → 第3段

            if (stage <= 2) {
                // 第 1、2 段：目标 100%，2 格内 50%
                hurtThroughArmor(target, atk * 1.0f, player);
                ninjaGaugeSplash(serverLevel, target, 2.0, atk * 0.5f, 0.0f, player);
            } else {
                // 第 3 段：目标 100%，5 格内 100%，再额外 560%（无视 12 点护甲）
                hurtThroughArmor(target, atk * 1.0f, player);
                ninjaGaugeSplash(serverLevel, target, 5.0, atk * 1.0f, 0.0f, player);

                hurtThroughArmorIgnoreFlat(target, atk * 5.6f, 12.0f, player);
                ninjaGaugeSplash(serverLevel, target, 5.0, atk * 5.6f, 12.0f, player);
            }

            // 粒子：目标身上 + 5 格内 大量红/黄/紫
            ninjaGaugeParticles(serverLevel, target);
        }

        // ===== 2. 叠充能 =====
        int charges = bumpItemInt(player, item, chargeComp, 1, 10);
        if (charges >= 10) {
            bumpItemInt(player, item, chargeComp, -10, 10);
            bumpItemInt(player, item, empComp, 3, 3);
        }
    }

    /** 组件 → 玩家持久化数据的键名 */
    private String spiritKey(net.minecraft.core.component.DataComponentType<Float> comp) {
        return comp == ModDataComponents.GOLDEN_ROSE_MAX.get()
                ? "golden_rose_max"
                : "golden_rose_hp";
    }

    /** 读取忆灵数值（存在玩家身上，换装备不会丢） */
    private float getSpiritFloat(Player player, net.minecraft.core.component.DataComponentType<Float> comp) {
        return player.getPersistentData().getFloat(spiritKey(comp));
    }

    /** 把玩家身上的"已记录伤害"镜像到佩戴的物品上（供 tooltip 显示） */
    private static void mirrorHospitableRecorded(Player player) {
        float recorded = player.getPersistentData().getFloat("hospitable_recorded");

        var curiosOpt = CuriosApi.getCuriosInventory(player);
        if (curiosOpt.isEmpty()) return;
        var handlerOpt = curiosOpt.get().getStacksHandler("charm");
        if (handlerOpt.isEmpty()) return;

        var stacks = handlerOpt.get().getStacks();
        for (int i = 0; i < stacks.getSlots(); i++) {
            var stack = stacks.getStackInSlot(i);
            if (stack.is(Moditems.The_Hospitable_Dolosian.get())) {
                stack.set(ModDataComponents.HOSPITABLE_RECORDED.get(), recorded);
            }
        }
    }

    /** 死龙血量写入玩家数据并镜像到物品 */
    private static void setDragonHp(Player player, float hp) {
        var data = player.getPersistentData();
        data.putFloat("desolation_dragon_hp", Math.max(0.0f, hp));
        mirrorDragon(player);
    }

    private static int getNewBud(Player player) {
        return player.getData(ModAttachments.NEW_BUD);
    }

    private static void setNewBud(Player player, int value) {
        player.setData(ModAttachments.NEW_BUD, Math.max(0, value));
    }

    private static float getDragonHp(Player player) {
        return player.getPersistentData().getFloat("desolation_dragon_hp");
    }

    private static float getDragonMax(Player player) {
        return player.getPersistentData().getFloat("desolation_dragon_max");
    }

    /** 把死龙血量与新蕊镜像到佩戴的物品（tooltip 显示用） */
    private static void mirrorDragon(Player player) {
        var data = player.getPersistentData();
        float hp = data.getFloat("desolation_dragon_hp");
        float max = data.getFloat("desolation_dragon_max");
        int bud = getNewBud(player);

        var curiosOpt = CuriosApi.getCuriosInventory(player);
        if (curiosOpt.isEmpty()) return;
        var handlerOpt = curiosOpt.get().getStacksHandler("charm");
        if (handlerOpt.isEmpty()) return;

        var stacks = handlerOpt.get().getStacks();
        for (int i = 0; i < stacks.getSlots(); i++) {
            var stack = stacks.getStackInSlot(i);
            if (!stack.is(Moditems.Desolation_Across_Palms.get())) continue;
            stack.set(ModDataComponents.NEW_BUD_STACKS.get(), bud);
            stack.set(ModDataComponents.DRAGON_HP.get(), hp);
            stack.set(ModDataComponents.DRAGON_MAX.get(), max);
        }
    }

    /** 死龙是否存活 */
    private static boolean hasDragon(Player player) {
        return getDragonHp(player) > 0.0f;
    }

    /** 造成真实伤害（无视护甲） */
    private static void dealTrueDamage(net.minecraft.world.entity.LivingEntity target,
                                       float amount, Player credit) {
        if (amount <= 0.0f) return;

        if (credit == null) {
            target.invulnerableTime = 0;
            target.hurt(target.damageSources().magic(), amount);
            target.invulnerableTime = 0;
            return;
        }

        if (!(target instanceof Player)) {
            target.setLastHurtByPlayer(credit);
        }

        skillDamageDepth++;
        try {
            var velocity = target.getDeltaMovement();
            target.hurt(target.damageSources().source(TRUE_DAMAGE_TYPE, credit), amount);
            target.setDeltaMovement(velocity);   // 技能伤害不产生击退
            target.hurtMarked = true;
        } finally {
            target.invulnerableTime = 0;
            skillDamageDepth--;
        }
    }

    /** 真实伤害类型：datapack 中标记为 bypasses_armor，完全无视护甲 */
    public static final net.minecraft.resources.ResourceKey<net.minecraft.world.damagesource.DamageType> TRUE_DAMAGE_TYPE =
            net.minecraft.resources.ResourceKey.create(
                    net.minecraft.core.registries.Registries.DAMAGE_TYPE,
                    net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(MOD_ID, "true_damage"));

    /** 写入忆灵数值，并同步到佩戴的物品上（供 tooltip 显示） */
    private void setSpiritFloat(Player player, net.minecraft.core.component.DataComponentType<Float> comp, float value) {
        player.getPersistentData().putFloat(spiritKey(comp), Math.max(0.0f, value));
        mirrorSpirit(player);
    }

    /** 把玩家的忆灵数据镜像到佩戴的「金玫之指」组件上（仅用于 tooltip） */
    private void mirrorSpirit(Player player) {
        var data = player.getPersistentData();
        float hp = data.getFloat("golden_rose_hp");
        float max = data.getFloat("golden_rose_max");

        var curiosOpt = CuriosApi.getCuriosInventory(player);
        if (curiosOpt.isEmpty()) return;
        var handlerOpt = curiosOpt.get().getStacksHandler("charm");
        if (handlerOpt.isEmpty()) return;

        var stacks = handlerOpt.get().getStacks();
        for (int i = 0; i < stacks.getSlots(); i++) {
            var stack = stacks.getStackInSlot(i);
            if (!stack.is(Moditems.Sword_Dance_Of_The_Golden_Rose.get())) continue;
            stack.set(ModDataComponents.GOLDEN_ROSE_HP.get(), hp);
            stack.set(ModDataComponents.GOLDEN_ROSE_MAX.get(), max);
        }
    }

    /** 忆灵是否存活 */
    private boolean hasSpirit(Player player) {
        return getSpiritFloat(player, ModDataComponents.GOLDEN_ROSE_HP.get()) > 0.0f;
    }

    /** 强化攻击溅射：球体内非友方，ignoreFlat > 0 时无视固定护甲点数 */
    private void ninjaGaugeSplash(ServerLevel serverLevel,
                                  net.minecraft.world.entity.LivingEntity center,
                                  double radius, float perTarget, float ignoreFlat, Player owner) {
        double cx = center.getX();
        double cy = center.getY();
        double cz = center.getZ();
        double r2 = radius * radius;

        for (var other : serverLevel.getEntitiesOfClass(
                net.minecraft.world.entity.LivingEntity.class,
                new net.minecraft.world.phys.AABB(cx - radius, cy - radius, cz - radius,
                        cx + radius, cy + radius, cz + radius))) {
            if (!other.isAlive()) continue;
            if (other == center || other == owner) continue;
            if (other.distanceToSqr(cx, cy, cz) > r2) continue;
            if (other instanceof Player) continue;
            if (other instanceof net.minecraft.world.entity.OwnableEntity ownable
                    && ownable.getOwner() != null) continue;

            if (ignoreFlat > 0.0f) {
                hurtThroughArmorIgnoreFlat(other, perTarget, ignoreFlat, owner);
            } else {
                hurtThroughArmor(other, perTarget, owner);
            }
        }
    }

    /** 强化攻击粒子：目标身上与 5 格球形范围，大量红/黄/紫 */
    private void ninjaGaugeParticles(ServerLevel serverLevel,
                                     net.minecraft.world.entity.LivingEntity target) {
        double x = target.getX();
        double y = target.getY() + target.getBbHeight() * 0.5;
        double z = target.getZ();

        // 目标身上
        serverLevel.sendParticles(new net.minecraft.core.particles.DustParticleOptions(
                new org.joml.Vector3f(1.0f, 0.2f, 0.2f), 1.5f), x, y, z, 30, 0.4, 0.6, 0.4, 0.05);
        serverLevel.sendParticles(new net.minecraft.core.particles.DustParticleOptions(
                new org.joml.Vector3f(1.0f, 0.9f, 0.2f), 1.5f), x, y, z, 30, 0.4, 0.6, 0.4, 0.05);
        serverLevel.sendParticles(new net.minecraft.core.particles.DustParticleOptions(
                new org.joml.Vector3f(0.65f, 0.25f, 0.9f), 1.5f), x, y, z, 30, 0.4, 0.6, 0.4, 0.05);

        // 5 格球形范围
        serverLevel.sendParticles(new net.minecraft.core.particles.DustParticleOptions(
                new org.joml.Vector3f(1.0f, 0.2f, 0.2f), 1.2f), x, y + 1.0, z, 80, 5.0, 3.0, 5.0, 0.04);
        serverLevel.sendParticles(new net.minecraft.core.particles.DustParticleOptions(
                new org.joml.Vector3f(1.0f, 0.9f, 0.2f), 1.2f), x, y + 1.0, z, 80, 5.0, 3.0, 5.0, 0.04);
        serverLevel.sendParticles(new net.minecraft.core.particles.DustParticleOptions(
                new org.joml.Vector3f(0.65f, 0.25f, 0.9f), 1.2f), x, y + 1.0, z, 80, 5.0, 3.0, 5.0, 0.04);
    }

    /** 云火昭：受到"无视护甲"的伤害时，额外受到攻击者 100% 攻击力的伤害（过护甲） */
    private void onCloudflameIgnoredHit(net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent event) {
        var victim = event.getEntity();
        if (victim.level().isClientSide()) return;
        if (!victim.hasEffect(ModEffects.CLOUDFLAME_LUSTER)) return;

        // 必须有攻击者
        if (!(event.getSource().getEntity() instanceof net.minecraft.world.entity.LivingEntity attacker)) return;
        if (attacker == victim) return;

        // 只对"无视护甲"的伤害类型生效（magic / generic 等）
        if (!event.getSource().is(net.minecraft.tags.DamageTypeTags.BYPASSES_ARMOR)) return;

        float extra = (float) attacker.getAttributeValue(
                net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE);
        if (extra <= 0.0f) return;

        hurtThroughArmor(victim, extra, attacker instanceof Player p ? p : null);
    }

    /** 善盈后福：每秒给 5 格内非友方挂 15 秒【云火昭】 */
    private void onFortuneFollowsTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return;
        if (player.tickCount % 20 != 0) return;   // 每秒
        if (countCharmItems(player, Moditems.Fortune_Follows_Where_Virtue_Spreads.get()) == 0) return;
        if (!(player.level() instanceof ServerLevel serverLevel)) return;

        for (var target : serverLevel.getEntitiesOfClass(
                net.minecraft.world.entity.LivingEntity.class,
                player.getBoundingBox().inflate(5.0))) {
            if (!target.isAlive()) continue;
            if (target == player) continue;
            if (target.distanceToSqr(player) > 25.0) continue;
            if (target instanceof Player) continue;
            if (target instanceof net.minecraft.world.entity.OwnableEntity ownable
                    && ownable.getOwner() != null) continue;

            target.addEffect(new MobEffectInstance(ModEffects.CLOUDFLAME_LUSTER, 300, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()), player);
        }
    }

    /** 倾诉之肉身：每秒给自己与 5 格内队友挂 15 秒【倾诉之肉身】 */
    private void onSorrowingBodyTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return;
        if (player.tickCount % 20 != 0) return;   // 每秒
        if (countCharmItems(player, Moditems.The_Sorrowing_Body.get()) == 0) return;

        // 自己
        player.addEffect(new MobEffectInstance(ModEffects.SORROWING_BODY, 300, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));

        // 5 格内队友（玩家 + 自己驯服的生物）
        for (var ally : getAllies(player, 5.0)) {
            if (ally == player) continue;
            if (ally.distanceToSqr(player) > 25.0) continue;
            ally.addEffect(new MobEffectInstance(ModEffects.SORROWING_BODY, 300, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()), player);
        }
    }

    // ===== 拿来吧你 =====

    /** 拿来吧你：攻击给目标叠 1 级永久【解读】（上限 42 级） */
    private void onHandThemOverHit(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        var source = event.getSource();
        if (!(source.getEntity() instanceof Player player)) return;
        if (source.getEntity() == event.getEntity()) return;
        if (!(event.getEntity() instanceof net.minecraft.world.entity.LivingEntity target)) return;
        if (player.level().isClientSide()) return;

        if (countCharmItems(player, Moditems.Hand_Them_Over.get()) == 0) return;

        MobEffectInstance cur = target.getEffect(ModEffects.INTERPRETATION);
        int curLevel = cur == null ? 0 : cur.getAmplifier() + 1;
        if (curLevel >= 42) return;

        int nextLevel = curLevel + 1;

        // duration = -1 → 永久
        target.addEffect(new MobEffectInstance(
                ModEffects.INTERPRETATION,
                MobEffectInstance.INFINITE_DURATION,
                nextLevel - 1, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()), player);
    }

    /** 【解读】：佩戴者对持有者的伤害每级 +8% */
    private void onInterpretationDamage(net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent event) {
        var target = event.getEntity();
        if (target.level().isClientSide()) return;

        MobEffectInstance inst = target.getEffect(ModEffects.INTERPRETATION);
        if (inst == null) return;

        // 必须是"佩戴了拿来吧你"的玩家在打
        if (!(event.getSource().getEntity() instanceof Player attacker)) return;
        if (countCharmItems(attacker, Moditems.Hand_Them_Over.get()) == 0) return;
        if (attacker == target) return;

        int level = Math.min(inst.getAmplifier() + 1, 42);
        event.setAmount(event.getAmount() * (1.0f + 0.08f * level));
    }

    // ===== 金玫之指 =====

    /** 攻击：挂【间隙织线】、召唤忆灵、30% 追伤、治疗忆灵、忆灵辅助攻击 */
    private void onGoldenRoseHit(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        var source = event.getSource();
        if (!(source.getEntity() instanceof Player player)) return;
        if (source.getEntity() == event.getEntity()) return;
        if (!(event.getEntity() instanceof net.minecraft.world.entity.LivingEntity target)) return;
        if (player.level().isClientSide()) return;

        var item = Moditems.Sword_Dance_Of_The_Golden_Rose.get();
        if (countCharmItems(player, item) == 0) return;
        if (!(player.level() instanceof ServerLevel serverLevel)) return;

        var data = player.getPersistentData();
        var hpComp = ModDataComponents.GOLDEN_ROSE_HP.get();
        var maxComp = ModDataComponents.GOLDEN_ROSE_MAX.get();

        // 1. 间隙织线：只能存在一个目标
        if (data.hasUUID("stitch_current")) {
            var oldId = data.getUUID("stitch_current");
            if (!oldId.equals(target.getUUID())
                    && serverLevel.getEntity(oldId) instanceof net.minecraft.world.entity.LivingEntity old
                    && old.hasEffect(ModEffects.SEAMED_STITCH)) {
                old.removeEffect(ModEffects.SEAMED_STITCH);
            }
        }
        target.addEffect(new MobEffectInstance(
                ModEffects.SEAMED_STITCH, MobEffectInstance.INFINITE_DURATION, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()), player);
        data.putUUID("stitch_current", target.getUUID());

        // 2. 忆灵不存在 → 召唤
        if (!hasSpirit(player)) {
            float maxHp = player.getMaxHealth() * 0.66f + 72.0f;
            setSpiritFloat(player, maxComp, maxHp);
            setSpiritFloat(player, hpComp, maxHp);
            player.addEffect(new MobEffectInstance(ModEffects.SPIRIT_LINK, 40, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));
        }

        if (target.isDeadOrDying()) return;

        float atk = (float) player.getAttributeValue(
                net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE);

        // 3. 额外 30% 攻击力
        hurtThroughArmor(target, atk * 0.30f, player);

        // 4. 治疗忆灵 25% 生命上限
        float spiritMax = getSpiritFloat(player, maxComp);
        if (spiritMax > 0.0f) {
            setSpiritFloat(player, hpComp, Math.min(spiritMax, getSpiritFloat(player, hpComp) + spiritMax * 0.25f));
        }

        // 5. 忆灵辅助攻击：目标 110%，2 格内 66%
        hurtThroughArmor(target, atk * 1.10f, player);

        double cx = target.getX();
        double cy = target.getY();
        double cz = target.getZ();

        for (var other : serverLevel.getEntitiesOfClass(
                net.minecraft.world.entity.LivingEntity.class,
                new net.minecraft.world.phys.AABB(cx - 2, cy - 2, cz - 2, cx + 2, cy + 2, cz + 2))) {
            if (!other.isAlive()) continue;
            if (other == target || other == player) continue;
            if (other.distanceToSqr(cx, cy, cz) > 4.0) continue;
            if (other instanceof Player) continue;
            if (other instanceof net.minecraft.world.entity.OwnableEntity ownable
                    && ownable.getOwner() != null) continue;

            hurtThroughArmor(other, atk * 0.66f, player);
        }

        // 6. 线状淡黄粒子：从佩戴者连到目标
        goldenRoseLines(serverLevel, player, target);
    }

    /** 淡黄色线状粒子：只在目标身上与周边 2 格交叉穿插（不再连到佩戴者） */
    private void goldenRoseLines(ServerLevel serverLevel, Player player,
                                 net.minecraft.world.entity.LivingEntity target) {
        var color = new net.minecraft.core.particles.DustParticleOptions(
                new org.joml.Vector3f(1.0f, 0.95f, 0.5f), 1.2f);

        double ex = target.getX();
        double ey = target.getY() + target.getBbHeight() * 0.5;
        double ez = target.getZ();

        // 目标周边 2 格的交叉线
        for (int i = 0; i < 8; i++) {
            double angle = Math.PI * 2 * i / 8.0;
            for (int j = 1; j <= 6; j++) {
                double r = j * 0.33;
                serverLevel.sendParticles(color,
                        ex + Math.cos(angle) * r, ey + Math.sin(angle) * r * 0.6, ez + Math.sin(angle) * r,
                        1, 0.0, 0.0, 0.0, 0.0);
            }
        }
    }

    /** 受击：50% 概率把伤害转给忆灵 */
    private void onGoldenRoseHurt(net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent event) {
        if (!(event.getEntity() instanceof Player player)) return;
        if (player.level().isClientSide()) return;
        if (countCharmItems(player, Moditems.Sword_Dance_Of_The_Golden_Rose.get()) == 0) return;

        float hp = getSpiritFloat(player, ModDataComponents.GOLDEN_ROSE_HP.get());
        if (hp <= 0.0f) return;

        if (player.getRandom().nextFloat() >= 0.50f) return;

        float damage = event.getAmount();
        if (damage <= 0.0f) return;

        if (!(player.level() instanceof ServerLevel serverLevel)) return;

        // ===== 1. 护甲 + 韧性 =====
        float armor = (float) player.getAttributeValue(
                net.minecraft.world.entity.ai.attributes.Attributes.ARMOR);
        float toughness = (float) player.getAttributeValue(
                net.minecraft.world.entity.ai.attributes.Attributes.ARMOR_TOUGHNESS);
        float transferred = net.minecraft.world.damagesource.CombatRules.getDamageAfterAbsorb(
                player, damage, event.getSource(), armor, toughness);

        // ===== 2. 保护类附魔 =====
        float protection = net.minecraft.world.item.enchantment.EnchantmentHelper.getDamageProtection(
                serverLevel, player, event.getSource());
        transferred = net.minecraft.world.damagesource.CombatRules.getDamageAfterMagicAbsorb(
                transferred, protection);

        // ===== 3. 抗性提升：每级 -5%（原版在 actuallyHurt 里单独算）=====
        MobEffectInstance resistance = player.getEffect(
                net.minecraft.world.effect.MobEffects.DAMAGE_RESISTANCE);
        if (resistance != null) {
            int remaining = 25 - (resistance.getAmplifier() + 1) * 5;   // I级→20，II级→15 …
            transferred *= Math.max(0.0f, remaining / 25.0f);
        }

        if (transferred <= 0.0f) return;

        // ===== 4. 伤害吸收（黄心）：先扣黄心，剩下的才由忆灵承担 =====
        float absorption = player.getAbsorptionAmount();
        if (absorption > 0.0f) {
            float absorbed = Math.min(absorption, transferred);
            player.setAbsorptionAmount(absorption - absorbed);
            transferred -= absorbed;
        }

        if (transferred <= 0.0f) {
            // 黄心全吃掉了，这一刀就到此为止
            event.setAmount(0.0f);
            return;
        }

        // 这一刀不扣佩戴者的血
        event.setAmount(0.0f);

        float remain = hp - transferred;
        if (remain > 0.0f) {
            setSpiritFloat(player, ModDataComponents.GOLDEN_ROSE_HP.get(), remain);
        } else {
            // 忆灵消散
            setSpiritFloat(player, ModDataComponents.GOLDEN_ROSE_HP.get(), 0.0f);
            player.removeEffect(ModEffects.SPIRIT_LINK);

            // 回复 20 点饥饿值与饱食度
            restoreFood(player, 20);

            serverLevel.playSound(null, player.getX(), player.getY(), player.getZ(),
                    net.minecraft.sounds.SoundEvents.AMETHYST_BLOCK_BREAK,
                    net.minecraft.sounds.SoundSource.PLAYERS, 1.0f, 0.8f);
        }
    }

    /** 每秒：镜像忆灵数据到物品 + 续/清移速 */
    private void onGoldenRoseTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return;
        if (player.tickCount % 20 != 0) return;

        boolean worn = countCharmItems(player, Moditems.Sword_Dance_Of_The_Golden_Rose.get()) > 0;

        if (!worn) {
            if (player.hasEffect(ModEffects.SPIRIT_LINK)) {
                player.removeEffect(ModEffects.SPIRIT_LINK);
            }
            return;
        }

        // 数据一直在玩家身上，这里只是把数值刷新到当前戴的物品上
        mirrorSpirit(player);

        if (hasSpirit(player)) {
            player.addEffect(new MobEffectInstance(ModEffects.SPIRIT_LINK, 40, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));
        } else if (player.hasEffect(ModEffects.SPIRIT_LINK)) {
            player.removeEffect(ModEffects.SPIRIT_LINK);
        }
    }

    /** 佩戴者死亡 → 忆灵与织线一并清空 */
    private void onGoldenRoseOwnerDeath(net.neoforged.neoforge.event.entity.living.LivingDeathEvent event) {
        if (!(event.getEntity() instanceof Player player)) return;

        var data = player.getPersistentData();
        if (data.getFloat("golden_rose_max") <= 0.0f) return;

        data.putFloat("golden_rose_hp", 0.0f);
        data.remove("stitch_current");
        player.removeEffect(ModEffects.SPIRIT_LINK);
        mirrorSpirit(player);
    }

    /** 好忙好忙的缇宝：队友攻击时，佩戴者发动追加攻击（18% 生命上限） */
    private void onBusyAsTribbieHit(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        var source = event.getSource();
        if (!(source.getEntity() instanceof net.minecraft.world.entity.LivingEntity attacker)) return;
        if (source.getEntity() == event.getEntity()) return;
        if (!(event.getEntity() instanceof net.minecraft.world.entity.LivingEntity target)) return;
        if (attacker.level().isClientSide()) return;
        if (attacker == target) return;

        // 找到 attacker 周围 5 格内佩戴该饰品的玩家（不含 attacker 自己）
        for (Player owner : attacker.level().getEntitiesOfClass(
                Player.class, attacker.getBoundingBox().inflate(5.0))) {
            if (owner == attacker) continue;
            if (countCharmItems(owner, Moditems.Busy_As_Tribbie.get()) == 0) continue;
            if (attacker.distanceToSqr(owner) > 25.0) continue;

            // attacker 必须是 owner 的队友（这里：玩家即队友）
            if (!isAllyAttacker(owner, attacker)) continue;

            float damage = owner.getMaxHealth() * 0.18f;
            if (damage <= 0.0f) continue;

            // 1. 主目标
            hurtThroughArmor(target, damage, owner);
            if (hasLinkage(owner, 2)) {
                hurtThroughArmor(target, damage, owner);
            }

            // 2. 目标 5 格内非友方
            if (!(owner.level() instanceof ServerLevel serverLevel)) continue;

            double cx = target.getX();
            double cy = target.getY();
            double cz = target.getZ();

            for (var other : serverLevel.getEntitiesOfClass(
                    net.minecraft.world.entity.LivingEntity.class,
                    new net.minecraft.world.phys.AABB(cx - 5, cy - 5, cz - 5, cx + 5, cy + 5, cz + 5))) {
                if (!other.isAlive()) continue;
                if (other == target || other == owner) continue;
                if (other.distanceToSqr(cx, cy, cz) > 25.0) continue;
                if (other instanceof Player) continue;
                if (other instanceof net.minecraft.world.entity.OwnableEntity ownable
                        && ownable.getOwner() != null) continue;

                hurtThroughArmor(other, damage, owner);
            }

            // 3. 爆炸特效（只有视觉，无伤害）
            serverLevel.sendParticles(net.minecraft.core.particles.ParticleTypes.EXPLOSION_EMITTER,
                    cx, cy + 0.5, cz, 1, 0.0, 0.0, 0.0, 0.0);
            serverLevel.sendParticles(net.minecraft.core.particles.ParticleTypes.EXPLOSION,
                    cx, cy + 0.5, cz, 8, 2.5, 1.5, 2.5, 0.0);

            serverLevel.playSound(null, cx, cy, cz,
                    net.minecraft.sounds.SoundEvents.GENERIC_EXPLODE,
                    net.minecraft.sounds.SoundSource.PLAYERS, 0.8f, 1.4f);
        }
    }

    /** 血仇：效果结束 → 移除生命上限加成 */
    private void onVendettaExpired(net.neoforged.neoforge.event.entity.living.MobEffectEvent.Expired event) {
        var inst = event.getEffectInstance();
        if (inst == null) return;
        if (inst.getEffect().value() != ModEffects.VENDETTA.value()) return;
        clearVendettaHealth(event.getEntity());
    }

    /** 血仇：效果被移除 → 移除生命上限加成 */
    private void onVendettaRemoved(net.neoforged.neoforge.event.entity.living.MobEffectEvent.Remove event) {
        var inst = event.getEffectInstance();
        if (inst == null) return;   // 移除不存在的效果时 instance 为 null
        if (inst.getEffect().value() != ModEffects.VENDETTA.value()) return;
        clearVendettaHealth(event.getEntity());
    }

    /** 移除血仇的生命上限修饰符 */
    private void clearVendettaHealth(net.minecraft.world.entity.LivingEntity entity) {
        var healthAttr = entity.getAttribute(
                net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH);
        if (healthAttr == null) return;

        healthAttr.removeModifier(ModEffects.vendettaHealthId(entity));
    }

    // ===== 以血还血 =====

    /** 每 tick：累计充能、进出血仇、满 150 放弑神登神 */
    private void onBloodForBloodTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return;

        var data = player.getPersistentData();
        float last = data.getFloat("bfb_last_hp");
        float cur = player.getHealth();
        data.putFloat("bfb_last_hp", cur);

        var item = Moditems.Blood_For_Blood.get();
        if (countCharmItems(player, item) == 0) return;

        var chargeComp = ModDataComponents.BLOOD_CHARGES.get();

        // 1. 生命损失 → 充能（每 1% 上限 = 1 点）
        if (cur < last) {
            float accum = data.getFloat("bfb_accum") + (last - cur);
            float perPoint = Math.max(0.01f, player.getMaxHealth() * 0.01f);
            int gained = (int) (accum / perPoint);
            if (gained > 0) {
                accum -= gained * perPoint;
                bumpItemInt(player, item, chargeComp, gained, 200);
            }
            data.putFloat("bfb_accum", accum);
        }

        // 2. 不在血仇 → 满 100 进血仇
        if (!player.hasEffect(ModEffects.VENDETTA)) {
            int charges = bumpItemInt(player, item, chargeComp, 0, 200);
            if (charges >= 100) {
                bumpItemInt(player, item, chargeComp, -100, 200);
                player.addEffect(new MobEffectInstance(
                        ModEffects.VENDETTA, MobEffectInstance.INFINITE_DURATION, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));
                player.heal(player.getMaxHealth() * 0.25f);
            }
            return;
        }

        // 3. 血仇期间满 150 → 弑神登神
        int charges = bumpItemInt(player, item, chargeComp, 0, 200);
        if (charges >= 150) {
            bumpItemInt(player, item, chargeComp, -150, 200);
            castGodslayer(player);

            // 纷争之诗：额外释放一次不消耗充能的【弑神登神】
            if (hasLinkage(player, 3) && player.hasEffect(ModEffects.VENDETTA)) {
                if (player.level() instanceof ServerLevel secondLevel) {
                    later(secondLevel, 4, () -> castGodslayer(player));
                }
            }
        }
    }

    /** 攻击：消耗 35% 当前生命，打 110% 上限伤害 + 2 格 66% */
    private void onBloodForBloodAttack(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        var source = event.getSource();
        if (!(source.getEntity() instanceof Player player)) return;
        if (source.getEntity() == event.getEntity()) return;
        if (!(event.getEntity() instanceof net.minecraft.world.entity.LivingEntity target)) return;
        if (target.isDeadOrDying()) return;
        if (player.level().isClientSide()) return;
        if (countCharmItems(player, Moditems.Blood_For_Blood.get()) == 0) return;
        if (!(player.level() instanceof ServerLevel serverLevel)) return;

        // 1. 血量代价（最低保留 1 点）
        float cost = player.getHealth() * 0.35f;
        player.setHealth(Math.max(1.0f, player.getHealth() - cost));

        float dmg = player.getMaxHealth() * 1.10f;

        // 2. 主目标
        hurtThroughArmor(target, dmg, player);

        // 3. 2 格内非友方
        double cx = target.getX();
        double cy = target.getY();
        double cz = target.getZ();

        for (var other : serverLevel.getEntitiesOfClass(
                net.minecraft.world.entity.LivingEntity.class,
                new net.minecraft.world.phys.AABB(cx - 2, cy - 2, cz - 2, cx + 2, cy + 2, cz + 2))) {
            if (!other.isAlive()) continue;
            if (other == target || other == player) continue;
            if (other.distanceToSqr(cx, cy, cz) > 4.0) continue;
            if (other instanceof Player) continue;
            if (other instanceof net.minecraft.world.entity.OwnableEntity ownable
                    && ownable.getOwner() != null) continue;

            hurtThroughArmor(other, player.getMaxHealth() * 0.66f, player);
        }
    }

    /** 血仇期间：致命伤害 → 不死、退出血仇、回 50% 上限 */
    private void onBloodForBloodLethal(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Pre event) {
        if (!(event.getEntity() instanceof Player player)) return;
        if (player.level().isClientSide()) return;
        if (!player.hasEffect(ModEffects.VENDETTA)) return;
        if (countCharmItems(player, Moditems.Blood_For_Blood.get()) == 0) return;

        if (event.getNewDamage() < player.getHealth()) return;   // 不致命

        event.setNewDamage(0.0f);
        player.removeEffect(ModEffects.VENDETTA);
        player.heal(player.getMaxHealth() * 0.50f);
    }

    /** 向准心方向发射弑神登神 */
    private void castGodslayer(Player player) {
        castGodslayer(player, 0.0f);
    }

    private void castGodslayer(Player player, float yawOffset) {
        if (!(player.level() instanceof ServerLevel serverLevel)) return;

        var eye = player.getEyePosition();
        var dir = player.getLookAngle().normalize();

        if (yawOffset != 0.0f) {
            dir = dir.yRot((float) Math.toRadians(yawOffset));
        }

        GODSLAYER_SHOTS.add(new GodslayerShot(
                serverLevel, player.getUUID(), eye.add(dir.scale(1.0)), dir));
    }

    /** 弑神登神：飞行 + 粒子 + 碰撞 + 爆炸 */
    private void onGodslayerTick(net.neoforged.neoforge.event.tick.ServerTickEvent.Post event) {
        if (GODSLAYER_SHOTS.isEmpty()) return;

        var iterator = GODSLAYER_SHOTS.iterator();
        while (iterator.hasNext()) {
            var shot = iterator.next();
            shot.life++;

            // 红色浓密球形粒子
            for (int i = 0; i < 12; i++) {
                double rx = (shot.level.random.nextDouble() - 0.5) * 1.6;
                double ry = (shot.level.random.nextDouble() - 0.5) * 1.6;
                double rz = (shot.level.random.nextDouble() - 0.5) * 1.6;
                shot.level.sendParticles(
                        new net.minecraft.core.particles.DustParticleOptions(
                                new org.joml.Vector3f(0.9f, 0.05f, 0.05f), 1.8f),
                        shot.pos.x + rx, shot.pos.y + ry, shot.pos.z + rz,
                        1, 0.0, 0.0, 0.0, 0.0);
            }

            shot.pos = shot.pos.add(shot.dir.scale(1.2));

            // 撞地形
            var blockPos = net.minecraft.core.BlockPos.containing(shot.pos);
            if (!shot.level.getBlockState(blockPos).isAir()) {
                explodeGodslayer(shot, null);
                iterator.remove();
                continue;
            }

            // 撞生物
            net.minecraft.world.entity.LivingEntity hit = null;
            for (var e : shot.level.getEntitiesOfClass(
                    net.minecraft.world.entity.LivingEntity.class,
                    new net.minecraft.world.phys.AABB(shot.pos, shot.pos).inflate(1.2))) {
                if (!e.isAlive()) continue;
                if (e.getUUID().equals(shot.owner)) continue;
                hit = e;
                break;
            }

            if (hit != null) {
                explodeGodslayer(shot, hit);
                iterator.remove();
                continue;
            }

            // 超时
            if (shot.life > 80) {
                explodeGodslayer(shot, null);
                iterator.remove();
            }
        }
    }

    /** 爆炸结算 */
    private void explodeGodslayer(GodslayerShot shot, net.minecraft.world.entity.LivingEntity directHit) {
        ServerLevel level = shot.level;
        Player owner = level.getPlayerByUUID(shot.owner);
        if (owner == null) return;

        float maxHp = owner.getMaxHealth();

        if (directHit != null && directHit.isAlive()) {
            hurtThroughArmor(directHit, maxHp * 2.80f, owner);
        }

        for (var other : level.getEntitiesOfClass(
                net.minecraft.world.entity.LivingEntity.class,
                new net.minecraft.world.phys.AABB(shot.pos, shot.pos).inflate(4.0))) {
            if (!other.isAlive()) continue;
            if (other == directHit || other == owner) continue;
            if (other instanceof Player) continue;
            if (other instanceof net.minecraft.world.entity.OwnableEntity ownable
                    && ownable.getOwner() != null) continue;
            if (other.distanceToSqr(shot.pos) > 16.0) continue;

            hurtThroughArmor(other, maxHp * 1.68f, owner);
        }

        // 玻璃破碎音效 + 爆炸粒子
        level.playSound(null, shot.pos.x, shot.pos.y, shot.pos.z,
                net.minecraft.sounds.SoundEvents.GLASS_BREAK,
                net.minecraft.sounds.SoundSource.PLAYERS, 2.0f, 0.7f);

        level.sendParticles(net.minecraft.core.particles.ParticleTypes.EXPLOSION_EMITTER,
                shot.pos.x, shot.pos.y, shot.pos.z, 2, 0.0, 0.0, 0.0, 0.0);

        for (int i = 0; i < 40; i++) {
            double ox = (level.random.nextDouble() - 0.5) * 4.0;
            double oy = (level.random.nextDouble() - 0.5) * 4.0;
            double oz = (level.random.nextDouble() - 0.5) * 4.0;
            level.sendParticles(
                    new net.minecraft.core.particles.DustParticleOptions(
                            new org.joml.Vector3f(0.9f, 0.05f, 0.05f), 1.8f),
                    shot.pos.x + ox, shot.pos.y + oy, shot.pos.z + oz,
                    1, 0.0, 0.0, 0.0, 0.0);
        }
    }

    /** 质性揭露：佩戴者每攻击一次，目标额外 +1 级【弱点】并受到佩戴者 100% 攻击力伤害 */
    private void onBaredQualityHit(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        var source = event.getSource();
        if (!(source.getEntity() instanceof Player attacker)) return;
        if (source.getEntity() == event.getEntity()) return;
        if (!(event.getEntity() instanceof net.minecraft.world.entity.LivingEntity target)) return;
        if (target.isDeadOrDying()) return;
        if (attacker.level().isClientSide()) return;

        // 只有佩戴「四分明哲，三重至高」的玩家攻击才触发
        if (countCharmItems(attacker, Moditems.Tetrad_Wisdom_Reigns_Thrice.get()) == 0) return;

        // 目标必须处于【质性揭露】状态
        if (!target.hasEffect(ModEffects.BARED_QUALITY)) return;

        // 1. 额外 +1 级【弱点】（上限 5 级）
        MobEffectInstance weakness = target.getEffect(ModEffects.WEAKNESS);
        int curLevel = weakness == null ? 0 : weakness.getAmplifier() + 1;
        int nextLevel = Math.min(curLevel + 1, 5);

        target.addEffect(new MobEffectInstance(ModEffects.WEAKNESS, 300, nextLevel - 1, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()), attacker);

        // 2. 受到佩戴者 100% 攻击力的伤害（过护甲）
        float damage = (float) attacker.getAttributeValue(
                net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE);
        if (damage <= 0.0f) return;

        hurtThroughArmor(target, damage, attacker);
    }

    /** 四分明哲：攻击叠【弱点】，满 5 级给【质性揭露】 */
    private void onTetradWisdomHit(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        var source = event.getSource();
        if (!(source.getEntity() instanceof Player player)) return;
        if (source.getEntity() == event.getEntity()) return;
        if (!(event.getEntity() instanceof net.minecraft.world.entity.LivingEntity target)) return;
        if (target.isDeadOrDying()) return;
        if (player.level().isClientSide()) return;

        if (countCharmItems(player, Moditems.Tetrad_Wisdom_Reigns_Thrice.get()) == 0) return;

        // 1. 【弱点】叠 1 级（15 秒，上限 5 级）
        MobEffectInstance weakness = target.getEffect(ModEffects.WEAKNESS);
        int curLevel = weakness == null ? 0 : weakness.getAmplifier() + 1;
        int nextLevel = Math.min(curLevel + 1, 5);

        target.addEffect(new MobEffectInstance(ModEffects.WEAKNESS, 300, nextLevel - 1, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()), player);

        // 2. 满 5 级 → 【质性揭露】（无限时间）
        if (nextLevel >= 5 && !target.hasEffect(ModEffects.BARED_QUALITY)) {
            target.addEffect(new MobEffectInstance(
                    ModEffects.BARED_QUALITY,
                    MobEffectInstance.INFINITE_DURATION,
                    0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()), player);
        }
    }

    /** 四分明哲：对【质性揭露】目标伤害 +30% */
    private void onTetradWisdomDamage(net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent event) {
        var target = event.getEntity();
        if (target.level().isClientSide()) return;
        if (!target.hasEffect(ModEffects.BARED_QUALITY)) return;

        if (!(event.getSource().getEntity() instanceof Player attacker)) return;
        if (countCharmItems(attacker, Moditems.Tetrad_Wisdom_Reigns_Thrice.get()) == 0) return;
        if (attacker == target) return;

        event.setAmount(event.getAmount() * 1.30f);
    }

    // ===== 热情好客的多洛斯人 =====

    /** 攻击：施加/转移【老主顾】 */
    private void onHospitableHit(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        var source = event.getSource();
        if (!(source.getEntity() instanceof Player player)) return;
        if (source.getEntity() == event.getEntity()) return;
        if (!(event.getEntity() instanceof net.minecraft.world.entity.LivingEntity target)) return;
        if (target.isDeadOrDying()) return;
        if (player.level().isClientSide()) return;
        if (!(player.level() instanceof ServerLevel serverLevel)) return;

        if (countCharmItems(player, Moditems.The_Hospitable_Dolosian.get()) == 0) return;

        var data = player.getPersistentData();

        net.minecraft.world.entity.LivingEntity current = null;
        if (data.hasUUID("hospitable_target")) {
            var e = serverLevel.getEntity(data.getUUID("hospitable_target"));
            if (e instanceof net.minecraft.world.entity.LivingEntity living && living.isAlive()
                    && living.hasEffect(ModEffects.REGULAR_CUSTOMER)) {
                current = living;
            }
        }

        // 同目标：只刷新
        if (current == target || current == null) {
            target.addEffect(new MobEffectInstance(ModEffects.REGULAR_CUSTOMER, 600, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()), player);
            data.putUUID("hospitable_target", target.getUUID());
            return;
        }

        // 不同目标：只有"上限更高"才转移
        if (target.getMaxHealth() > current.getMaxHealth()) {
            current.removeEffect(ModEffects.REGULAR_CUSTOMER);
            target.addEffect(new MobEffectInstance(ModEffects.REGULAR_CUSTOMER, 600, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()), player);
            data.putUUID("hospitable_target", target.getUUID());
        }
    }

    /** 队友攻击【老主顾】：记录 12% 非真伤 + 佩戴者追加 150% 攻击力 */
    private void onHospitableAllyHit(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        var victim = event.getEntity();
        if (victim.level().isClientSide()) return;
        if (!(event.getSource().getEntity() instanceof net.minecraft.world.entity.LivingEntity attacker)) return;
        if (attacker == victim) return;
        if (!victim.hasEffect(ModEffects.REGULAR_CUSTOMER)) return;

        for (Player owner : victim.level().getEntitiesOfClass(
                Player.class, victim.getBoundingBox().inflate(5.0))) {
            if (owner == attacker) continue;
            if (countCharmItems(owner, Moditems.The_Hospitable_Dolosian.get()) == 0) continue;
            if (attacker.distanceToSqr(owner) > 25.0) continue;
            if (!isAllyAttacker(owner, attacker)) continue;

            var data = owner.getPersistentData();
            if (!data.hasUUID("hospitable_target")) continue;
            if (!data.getUUID("hospitable_target").equals(victim.getUUID())) continue;

            // 1. 记录 12% 非真实伤害
            if (!event.getSource().is(net.minecraft.tags.DamageTypeTags.BYPASSES_ARMOR)) {
                float recorded = data.getFloat("hospitable_recorded") + event.getNewDamage() * 0.12f;
                data.putFloat("hospitable_recorded", recorded);
                mirrorHospitableRecorded(owner);
            }

            // 2. 佩戴者追加攻击 150%
            float atk = (float) owner.getAttributeValue(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE);
            hurtThroughArmor(victim, atk * 1.5f, owner);
        }
    }

    /** C + 右键：收账一击 */
    public static void castHospitableFinisher(Player player, int entityId) {
        if (!(player.level() instanceof ServerLevel level)) return;
        if (countCharmItems(player, Moditems.The_Hospitable_Dolosian.get()) == 0) return;

        var entity = level.getEntity(entityId);
        if (!(entity instanceof net.minecraft.world.entity.LivingEntity target)) return;
        if (target == player) return;

        var data = player.getPersistentData();
        float recorded = data.getFloat("hospitable_recorded");

        // 释放后清空已记录伤害（先取出数值再清零，后续伤害仍用取出的值结算）
        data.putFloat("hospitable_recorded", 0.0f);
        mirrorHospitableRecorded(player);

        float atk = (float) player.getAttributeValue(
                net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE);

        // 黄色粒子 + 猫叫
        level.sendParticles(
                new net.minecraft.core.particles.DustParticleOptions(
                        new org.joml.Vector3f(1.0f, 0.85f, 0.2f), 1.5f),
                target.getX(), target.getY() + target.getBbHeight() * 0.5, target.getZ(),
                60, 0.5, 0.8, 0.5, 0.05);

        level.playSound(null, target.getX(), target.getY(), target.getZ(),
                net.minecraft.sounds.SoundEvents.CAT_AMBIENT,
                net.minecraft.sounds.SoundSource.PLAYERS, 1.0f, 1.0f);

        // 第一段：120% 攻击力 + 25% 记录真伤
        hurtThroughArmor(target, atk * 1.2f, player);
        dealTrueDamage(target, recorded * 0.25f, player);

        // 收集第二段目标：目标 + 2 格内非友方
        java.util.List<net.minecraft.world.entity.LivingEntity> victims = new java.util.ArrayList<>();
        victims.add(target);

        for (var other : level.getEntitiesOfClass(
                net.minecraft.world.entity.LivingEntity.class,
                target.getBoundingBox().inflate(2.0))) {
            if (!other.isAlive()) continue;
            if (other == target || other == player) continue;
            if (other.distanceToSqr(target) > 4.0) continue;
            if (other instanceof Player) continue;
            if (other instanceof net.minecraft.world.entity.OwnableEntity ownable
                    && ownable.getOwner() != null) continue;
            victims.add(other);
        }

        // 第二段：每个目标 40% 攻击力
        for (var v : victims) {
            hurtThroughArmor(v, atk * 0.40f, player);
        }

        // 第二段：75% 记录真伤均分
        float pool = recorded * 0.75f;
        if (pool > 0.0f) {
            float share = pool / victims.size();
            for (var v : victims) {
                dealTrueDamage(v, share, player);
            }
        }
    }

    /** 遐蝶·伤害强化：每级使造成的伤害提高 20% */
    private void onCastoriceDamageBoost(net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent event) {
        if (event.getEntity().level().isClientSide()) return;

        if (!(event.getSource().getEntity() instanceof net.minecraft.world.entity.LivingEntity attacker)) return;

        MobEffectInstance inst = attacker.getEffect(ModEffects.CASTORICE_DAMAGE_BOOST);
        if (inst == null) return;

        int level = inst.getAmplifier() + 1;
        event.setAmount(event.getAmount() * (1.0f + 0.20f * level));
    }

    /** 震彻寂壤的怒啸：每级使造成的伤害提高 10% */
    private void onRoarRumblesDamage(net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent event) {
        if (event.getEntity().level().isClientSide()) return;

        if (!(event.getSource().getEntity() instanceof net.minecraft.world.entity.LivingEntity attacker)) return;

        MobEffectInstance inst = attacker.getEffect(ModEffects.ROAR_RUMBLES_REALM);
        if (inst == null) return;

        int level = inst.getAmplifier() + 1;
        event.setAmount(event.getAmount() * (1.0f + 0.10f * level));
    }

    // ===== 掌心淌过的荒芜 =====

    /** 损失生命 → 新蕊 + 遐蝶·伤害强化 */
    private void onDesolationHurt(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        var victim = event.getEntity();
        if (victim.level().isClientSide()) return;
        if (event.getNewDamage() <= 0.0f) return;

        // 候选：受害者自己（若是玩家）+ 5 格内的其他玩家
        java.util.List<Player> candidates = new java.util.ArrayList<>();
        if (victim instanceof Player selfPlayer) {
            candidates.add(selfPlayer);
        }
        for (Player nearby : victim.level().getEntitiesOfClass(
                Player.class, victim.getBoundingBox().inflate(5.0))) {
            if (!candidates.contains(nearby)) {
                candidates.add(nearby);
            }
        }

        for (Player owner : candidates) {
            if (countCharmItems(owner, Moditems.Desolation_Across_Palms.get()) == 0) continue;
            if (victim != owner && !getAllies(owner, 5.0).contains(victim)) continue;
            if (victim != owner && victim.distanceToSqr(owner) > 25.0) continue;

            // 累积小数伤害，凑够 1 点才结算
            float acc = owner.getData(ModAttachments.BUD_ACCUM) + (float) event.getNewDamage();
            int gained = (int) Math.floor(acc);

            if (gained > 0) {
                acc -= gained;
                int budMult = hasLinkage(owner, 4) ? 3 : 1;
                setNewBud(owner, getNewBud(owner) + gained * budMult);
            }

            owner.setData(ModAttachments.BUD_ACCUM, acc);

            // 遐蝶·伤害强化 +1 级（15 秒，最多 3 级）
            MobEffectInstance cur = owner.getEffect(ModEffects.CASTORICE_DAMAGE_BOOST);
            int curLevel = cur == null ? 0 : cur.getAmplifier() + 1;
            int nextLevel = Math.min(curLevel + 1, 3);
            owner.addEffect(new MobEffectInstance(
                    ModEffects.CASTORICE_DAMAGE_BOOST, 300, nextLevel - 1, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));
        }
    }

    /** 死龙护盾：生命值最低保留 1 点，差额 ×5 由死龙承受 */
    private void onDragonGuard(net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent event) {
        if (!(event.getEntity() instanceof Player victim)) return;
        if (victim.level().isClientSide()) return;

        for (Player owner : victim.level().getEntitiesOfClass(
                Player.class, victim.getBoundingBox().inflate(5.0))) {
            if (!hasDragon(owner)) continue;
            if (victim != owner && !getAllies(owner, 5.0).contains(victim)) continue;
            if (victim != owner && victim.distanceToSqr(owner) > 25.0) continue;

            float damage = event.getAmount();
            float allowed = Math.max(0.0f, victim.getHealth() - 1.0f);   // 最多打到剩 1 血
            if (damage <= allowed) continue;

            event.setAmount(allowed);

            float overflow = damage - allowed;
            float dragonHp = getDragonHp(owner) - overflow * 5.0f;

            if (dragonHp > 0.0f) {
                setDragonHp(owner, dragonHp);
            } else {
                setDragonHp(owner, 0.0f);
                killDragon(owner);
            }
            return;
        }
    }

    /** 每 20 tick：死龙存在时维持【遗世冥域】 */
    private void onDesolationTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return;
        if (player.tickCount % 20 != 0) return;
        if (countCharmItems(player, Moditems.Desolation_Across_Palms.get()) == 0) return;

        // 每秒把【新蕊】镜像到物品（tooltip 显示）
        mirrorDragon(player);

        if (hasDragon(player)) {
            player.addEffect(new MobEffectInstance(
                    ModEffects.LOST_NETHERLAND, 40, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));
        }
    }

    /** C + 右键：召唤死龙 */
    public static void castDesolationDragon(Player player) {
        if (!(player.level() instanceof ServerLevel level)) return;
        if (countCharmItems(player, Moditems.Desolation_Across_Palms.get()) == 0) return;

        if (hasDragon(player)) {
            player.displayClientMessage(
                    net.minecraft.network.chat.Component.literal("§7死龙仍在场"), true);
            return;
        }

        var data = player.getPersistentData();
        long now = level.getGameTime();

        if (player.getCooldowns().isOnCooldown(Moditems.Desolation_Across_Palms.get())
                || now < data.getLong("desolation_cooldown")) {
            long remain = Math.max(0L, data.getLong("desolation_cooldown") - now) / 20L;
            player.displayClientMessage(
                    net.minecraft.network.chat.Component.literal("§c死龙冷却中：" + remain + " 秒"), true);
            return;
        }

        int bud = getNewBud(player);
        if (bud <= 0) {
            player.displayClientMessage(
                    net.minecraft.network.chat.Component.literal("§7【新蕊】不足，无法召唤死龙"), true);
            return;
        }

        float hp = bud;
        data.putFloat("desolation_dragon_max", hp);

        // 生死之诗：召唤时快照【新蕊】数量与每点增伤倍率
        if (hasLinkage(player, 4)) {
            int nearbyFoes = 0;
            for (var near : level.getEntitiesOfClass(
                    net.minecraft.world.entity.LivingEntity.class,
                    player.getBoundingBox().inflate(5.0))) {
                if (!near.isAlive() || near == player) continue;
                if (near.distanceToSqr(player) > 25.0) continue;
                if (near instanceof Player p && getAllies(player, 5.0).contains(p)) continue;
                nearbyFoes++;
            }

            data.putFloat("hearts_bud_rate", nearbyFoes <= 2 ? 0.0048f : 0.0024f);
            data.putInt("hearts_bud_snapshot", bud);
        }
        data.putFloat("desolation_dragon_hp", hp);
        // 不清空【新蕊】——它只是用来给死龙定血量
        mirrorDragon(player);

        // 紫色 + 末影粒子 + 末影龙音效
        level.sendParticles(new net.minecraft.core.particles.DustParticleOptions(
                        new org.joml.Vector3f(0.6f, 0.2f, 0.9f), 1.5f),
                player.getX(), player.getY() + 1.0, player.getZ(),
                120, 2.0, 1.5, 2.0, 0.05);
        level.sendParticles(net.minecraft.core.particles.ParticleTypes.PORTAL,
                player.getX(), player.getY() + 1.0, player.getZ(),
                150, 2.0, 1.5, 2.0, 0.8);
        level.playSound(null, player.getX(), player.getY(), player.getZ(),
                net.minecraft.sounds.SoundEvents.ENDER_DRAGON_GROWL,
                net.minecraft.sounds.SoundSource.PLAYERS, 1.5f, 1.0f);

        // 遗世冥域
        player.addEffect(new MobEffectInstance(
                ModEffects.LOST_NETHERLAND, MobEffectInstance.INFINITE_DURATION, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));

        // 怒啸：自己 + 5 格内队友
        player.addEffect(new MobEffectInstance(ModEffects.ROAR_RUMBLES_REALM, 300, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));
        for (var ally : getAllies(player, 5.0)) {
            if (ally == player) continue;
            if (ally.distanceToSqr(player) > 25.0) continue;
            ally.addEffect(new MobEffectInstance(ModEffects.ROAR_RUMBLES_REALM, 300, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()), player);
        }
    }

    /** 死龙消失：移除遗世冥域 + 冷却 + 6 次爆发 */
    private void killDragon(Player owner) {
        if (!(owner.level() instanceof ServerLevel level)) return;

        owner.removeEffect(ModEffects.LOST_NETHERLAND);
        owner.getPersistentData().putLong("desolation_cooldown", level.getGameTime() + 400);

        // 物品冷却（图标扫描动画）+ 提示
        owner.getCooldowns().addCooldown(Moditems.Desolation_Across_Palms.get(), 400);
        owner.displayClientMessage(
                net.minecraft.network.chat.Component.literal("§c死龙已消散，冷却中…"), true);

        mirrorDragon(owner);

        float maxHp = owner.getMaxHealth();

        for (int i = 0; i < 6; i++) {
            final int index = i;
            later(level, i * 8, () -> {
                if (!owner.isAlive()) return;

                double r = 1.0 + index * 1.2;   // 球体由小到大

                level.sendParticles(new net.minecraft.core.particles.DustParticleOptions(
                                new org.joml.Vector3f(0.6f, 0.2f, 0.9f), 1.6f),
                        owner.getX(), owner.getY() + 1.0, owner.getZ(),
                        90, r, r * 0.6, r, 0.06);

                level.playSound(null, owner.getX(), owner.getY(), owner.getZ(),
                        net.minecraft.sounds.SoundEvents.GENERIC_EXPLODE,
                        net.minecraft.sounds.SoundSource.PLAYERS, 1.0f, 0.8f);

                // 伤害：5 格内非友方
                for (var other : level.getEntitiesOfClass(
                        net.minecraft.world.entity.LivingEntity.class,
                        owner.getBoundingBox().inflate(5.0))) {
                    if (!other.isAlive()) continue;
                    if (other == owner) continue;
                    if (other.distanceToSqr(owner) > 25.0) continue;
                    if (other instanceof Player) continue;
                    if (other instanceof net.minecraft.world.entity.OwnableEntity ownable
                            && ownable.getOwner() != null) continue;

                    hurtThroughArmor(other, maxHp * 0.40f, owner);
                }

                // 治疗：自己 + 5 格内队友
                float heal = maxHp * 0.06f + 80.0f;
                owner.heal(heal);

                for (var ally : owner.level().getEntitiesOfClass(
                        Player.class, owner.getBoundingBox().inflate(5.0))) {
                    if (ally == owner) continue;
                    if (ally.distanceToSqr(owner) > 25.0) continue;
                    ally.heal(heal);
                }
            });
        }
    }

    // ===== 疗愈世间的晨曦 =====

    private static float getIcaHp(Player player) {
        return player.getPersistentData().getFloat("ica_hp");
    }

    private static float getIcaMax(Player player) {
        return player.getPersistentData().getFloat("ica_max");
    }

    private static void setIcaHp(Player player, float hp) {
        player.getPersistentData().putFloat("ica_hp", Math.max(0.0f, hp));
        mirrorIca(player);
    }

    private static float getIcaAcc(Player player) {
        return player.getPersistentData().getFloat("ica_heal_acc");
    }

    private static void addIcaAcc(Player player, float amount) {
        if (amount <= 0.0f) return;
        player.getPersistentData().putFloat("ica_heal_acc", getIcaAcc(player) + amount);
        mirrorIca(player);
    }

    /** 把小伊卡血量镜像到佩戴的物品（tooltip 显示用） */
    private static void mirrorIca(Player player) {
        var data = player.getPersistentData();
        float hp = data.getFloat("ica_hp");
        float max = data.getFloat("ica_max");
        float acc = data.getFloat("ica_heal_acc");

        var curiosOpt = CuriosApi.getCuriosInventory(player);
        if (curiosOpt.isEmpty()) return;
        var handlerOpt = curiosOpt.get().getStacksHandler("charm");
        if (handlerOpt.isEmpty()) return;

        var stacks = handlerOpt.get().getStacks();
        for (int i = 0; i < stacks.getSlots(); i++) {
            var stack = stacks.getStackInSlot(i);
            if (!stack.is(Moditems.First_Light_Heals_The_World.get())) continue;
            stack.set(ModDataComponents.ICA_HP.get(), hp);
            stack.set(ModDataComponents.ICA_MAX.get(), max);
            stack.set(ModDataComponents.ICA_ACC.get(), acc);
        }
    }

    /** 治疗并累计治疗量 */
    private static void icaHeal(Player owner, net.minecraft.world.entity.LivingEntity target, float amount) {
        if (amount <= 0.0f || !target.isAlive()) return;

        float before = target.getHealth();
        target.heal(amount);
        float actual = target.getHealth() - before;

        if (actual > 0.0f) {
            addIcaAcc(owner, actual);
            grantIcaBuff(owner);
        }
    }

    /** 治疗触发：佩戴者获得 1 级【小伊卡·强化】（10 秒，最多 3 级） */
    private static void grantIcaBuff(Player owner) {
        MobEffectInstance cur = owner.getEffect(ModEffects.LITTLE_ICA_ENHANCEMENT);
        int curLevel = cur == null ? 0 : cur.getAmplifier() + 1;
        int nextLevel = Math.min(curLevel + 1, 3);

        owner.addEffect(new MobEffectInstance(
                ModEffects.LITTLE_ICA_ENHANCEMENT, 200, nextLevel - 1, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));
    }

    /** C + 右键：召唤 / 刷新小伊卡（20 秒冷却） */
    public static void castLittleIca(Player player) {
        if (!(player.level() instanceof ServerLevel serverLevel)) return;
        if (countCharmItems(player, Moditems.First_Light_Heals_The_World.get()) == 0) return;

        var data = player.getPersistentData();
        long now = serverLevel.getGameTime();

        if (player.getCooldowns().isOnCooldown(Moditems.First_Light_Heals_The_World.get())
                || now < data.getLong("ica_cooldown")) {
            long remain = Math.max(0L, data.getLong("ica_cooldown") - now) / 20L;
            player.displayClientMessage(
                    net.minecraft.network.chat.Component.literal("§c小伊卡冷却中：" + remain + " 秒"), true);
            return;
        }

        float ownerMax = player.getMaxHealth();
        float icaMax = ownerMax * 0.50f;

        // 召唤 / 刷新：生命上限与当前生命都按最新状态重置
        data.putFloat("ica_max", icaMax);
        setIcaHp(player, icaMax);

        rainbowParticles(serverLevel, player);
        serverLevel.playSound(null, player.getX(), player.getY(), player.getZ(),
                net.minecraft.sounds.SoundEvents.AMETHYST_BLOCK_CHIME,
                net.minecraft.sounds.SoundSource.PLAYERS, 1.2f, 1.4f);

        // 回饥饿
        restoreFood(player, 15);

        // 治疗自己与队友
        float heal = ownerMax * 0.10f + 20.0f;
        icaHeal(player, player, heal);
        for (var ally : getAllies(player, 5.0)) {
            if (ally == player) continue;
            if (ally.distanceToSqr(player) > 25.0) continue;
            icaHeal(player, ally, heal);
        }

        // 雨过天晴
        player.addEffect(new MobEffectInstance(ModEffects.AFTER_RAIN, 300, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));

        // 20 秒冷却
        data.putLong("ica_cooldown", now + 400);
        player.getCooldowns().addCooldown(Moditems.First_Light_Heals_The_World.get(), 400);
    }

    /** 七色彩虹粒子 */
    private static void rainbowParticles(ServerLevel level, Player player) {
        int[] colors = {0xFF0000, 0xFF7F00, 0xFFFF00, 0x00FF00, 0x0000FF, 0x4B0082, 0x8E44AD};
        double x = player.getX();
        double y = player.getY() + 1.0;
        double z = player.getZ();

        for (int c : colors) {
            float r = ((c >> 16) & 0xFF) / 255.0f;
            float g = ((c >> 8) & 0xFF) / 255.0f;
            float b = (c & 0xFF) / 255.0f;

            level.sendParticles(
                    new net.minecraft.core.particles.DustParticleOptions(
                            new org.joml.Vector3f(r, g, b), 1.4f),
                    x, y, z, 12, 0.8, 1.0, 0.8, 0.05);
        }
    }

    /** 攻击：召唤小伊卡 / 给小伊卡回血 / 雨过天晴时协同攻击 */
    private void onFirstLightAttack(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        var source = event.getSource();
        if (!(source.getEntity() instanceof Player player)) return;
        if (source.getEntity() == event.getEntity()) return;
        if (!(event.getEntity() instanceof net.minecraft.world.entity.LivingEntity target)) return;
        if (target.isDeadOrDying()) return;
        if (player.level().isClientSide()) return;
        if (!(player.level() instanceof ServerLevel serverLevel)) return;
        if (countCharmItems(player, Moditems.First_Light_Heals_The_World.get()) == 0) return;

        float ownerMax = player.getMaxHealth();

        // 小伊卡已存在时：攻击为其回血（召唤改由 C + 右键触发）
        if (getIcaHp(player) > 0.0f) {
            float icaMax = getIcaMax(player);
            float healed = Math.min(ownerMax * 0.12f + 24.0f, icaMax - getIcaHp(player));
            if (healed > 0.0f) {
                setIcaHp(player, getIcaHp(player) + healed);
                addIcaAcc(player, healed);
            }
        }

        // 雨过天晴期间：小伊卡协同攻击
        if (player.hasEffect(ModEffects.AFTER_RAIN) && getIcaHp(player) > 0.0f) {
            float acc = getIcaAcc(player);

            // 【小伊卡·强化】每级 +80% 小伊卡伤害
            MobEffectInstance icaBuff = player.getEffect(ModEffects.LITTLE_ICA_ENHANCEMENT);
            int icaLevel = icaBuff == null ? 0 : icaBuff.getAmplifier() + 1;

            float damage = acc * 0.20f * (1.0f + 0.80f * icaLevel);

            if (damage > 0.0f) {
                hurtThroughArmor(target, damage, player);

                double cx = target.getX();
                double cy = target.getY();
                double cz = target.getZ();

                for (var other : serverLevel.getEntitiesOfClass(
                        net.minecraft.world.entity.LivingEntity.class,
                        new net.minecraft.world.phys.AABB(cx - 5, cy - 5, cz - 5, cx + 5, cy + 5, cz + 5))) {
                    if (!other.isAlive()) continue;
                    if (other == target || other == player) continue;
                    if (other.distanceToSqr(cx, cy, cz) > 25.0) continue;
                    if (other instanceof Player) continue;
                    if (other instanceof net.minecraft.world.entity.OwnableEntity ownable
                            && ownable.getOwner() != null) continue;

                    hurtThroughArmor(other, damage, player);
                }

                // 淡青粒子
                serverLevel.sendParticles(
                        new net.minecraft.core.particles.DustParticleOptions(
                                new org.joml.Vector3f(0.6f, 0.95f, 1.0f), 1.4f),
                        cx, cy + 1.0, cz, 60, 5.0, 2.0, 5.0, 0.04);

                // 清空 50% 累计治疗量
                player.getPersistentData().putFloat("ica_heal_acc", acc * 0.50f);
            }
        }
    }

    /** 佩戴者受伤：50% 概率由小伊卡承担 */
    private void onIcaGuard(net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent event) {
        if (!(event.getEntity() instanceof Player player)) return;
        if (player.level().isClientSide()) return;
        if (countCharmItems(player, Moditems.First_Light_Heals_The_World.get()) == 0) return;
        if (getIcaHp(player) <= 0.0f) return;
        if (player.getRandom().nextFloat() >= 0.50f) return;
        if (!(player.level() instanceof ServerLevel serverLevel)) return;

        float damage = event.getAmount();
        if (damage <= 0.0f) return;

        // 护甲 + 韧性
        float armor = (float) player.getAttributeValue(
                net.minecraft.world.entity.ai.attributes.Attributes.ARMOR);
        float toughness = (float) player.getAttributeValue(
                net.minecraft.world.entity.ai.attributes.Attributes.ARMOR_TOUGHNESS);
        float transferred = net.minecraft.world.damagesource.CombatRules.getDamageAfterAbsorb(
                player, damage, event.getSource(), armor, toughness);

        // 保护类附魔
        float protection = net.minecraft.world.item.enchantment.EnchantmentHelper.getDamageProtection(
                serverLevel, player, event.getSource());
        transferred = net.minecraft.world.damagesource.CombatRules.getDamageAfterMagicAbsorb(
                transferred, protection);

        // 抗性提升
        MobEffectInstance resistance = player.getEffect(
                net.minecraft.world.effect.MobEffects.DAMAGE_RESISTANCE);
        if (resistance != null) {
            int remaining = 25 - (resistance.getAmplifier() + 1) * 5;
            transferred *= Math.max(0.0f, remaining / 25.0f);
        }

        if (transferred <= 0.0f) return;

        event.setAmount(0.0f);
        setIcaHp(player, getIcaHp(player) - transferred);
    }

    /** 佩戴者或队友失血：小伊卡消耗自身 4% 上限并治疗该目标 */
    private void onIcaHealOnLoss(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        var victim = event.getEntity();
        if (victim.level().isClientSide()) return;
        if (event.getNewDamage() <= 0.0f) return;

        java.util.List<Player> candidates = new java.util.ArrayList<>();
        if (victim instanceof Player selfPlayer) {
            candidates.add(selfPlayer);
        }
        for (Player nearby : victim.level().getEntitiesOfClass(
                Player.class, victim.getBoundingBox().inflate(5.0))) {
            if (!candidates.contains(nearby)) {
                candidates.add(nearby);
            }
        }

        for (Player owner : candidates) {
            if (countCharmItems(owner, Moditems.First_Light_Heals_The_World.get()) == 0) continue;
            if (victim != owner && !getAllies(owner, 5.0).contains(victim)) continue;
            if (victim != owner && victim.distanceToSqr(owner) > 25.0) continue;
            if (getIcaHp(owner) <= 0.0f) return;

            // 小伊卡消耗 4% 生命上限
            setIcaHp(owner, getIcaHp(owner) - getIcaMax(owner) * 0.04f);

            float heal = owner.getMaxHealth() * 0.02f + 2.0f;
            icaHeal(owner, victim, heal);

            // 雨过天晴：额外治疗自己与队友
            if (owner.hasEffect(ModEffects.AFTER_RAIN)) {
                icaHeal(owner, owner, heal);

                for (var ally : getAllies(owner, 5.0)) {
                    if (ally == owner) continue;
                    if (ally.distanceToSqr(owner) > 25.0) continue;
                    icaHeal(owner, ally, heal);
                }
            }
        }
    }

    /** 玩家近战攻击时清空目标无敌帧：避免目标着火时攻击被吞 */
    private void onAttackClearIframes(net.neoforged.neoforge.event.entity.player.AttackEntityEvent event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return;
        if (!(event.getTarget() instanceof net.minecraft.world.entity.LivingEntity target)) return;

        if (target.invulnerableTime > 0) {
            target.invulnerableTime = 0;
        }
    }
    /** 攻击事件触发的海妖状态施加（不受无敌帧影响） */
    private void onSirenAttackApply(net.neoforged.neoforge.event.entity.player.AttackEntityEvent event) {
        Player attacker = event.getEntity();
        if (attacker.level().isClientSide()) return;
        if (!(event.getTarget() instanceof net.minecraft.world.entity.LivingEntity target)) return;
        if (target == attacker || target.isDeadOrDying()) return;

        applySirenStatus(attacker, target);
    }

    /** 伤害事件触发（作为补充，两者共用同一套施加逻辑） */
    private void onSirenSongHit(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        if (!(event.getSource().getEntity() instanceof net.minecraft.world.entity.LivingEntity attacker)) return;
        if (event.getSource().getEntity() == event.getEntity()) return;
        if (!(event.getEntity() instanceof net.minecraft.world.entity.LivingEntity target)) return;
        if (target.isDeadOrDying()) return;
        if (attacker.level().isClientSide()) return;

        applySirenStatus(attacker, target);
    }

    /** 真正的施加逻辑：轮询四种状态 */
    private void applySirenStatus(net.minecraft.world.entity.LivingEntity attacker,
                                  net.minecraft.world.entity.LivingEntity target) {
        // 宠物攻击 → 视为主人的攻击
        Player attackerPlayer = attacker instanceof Player p ? p : null;
        if (attackerPlayer == null) {
            if (attacker instanceof net.minecraft.world.entity.OwnableEntity ownable
                    && ownable.getOwner() instanceof Player petOwner) {
                attackerPlayer = petOwner;
            }
        }
        if (attackerPlayer == null) return;
        var item = Moditems.The_Sirens_Sing.get();

        // 同一目标 2 tick 内只结算一次（避免攻击事件与伤害事件重复施加）
        var data = target.getPersistentData();
        long now = target.level().getGameTime();
        if (now - data.getLong("siren_last_tick") < 2) return;
        data.putLong("siren_last_tick", now);
        java.util.List<Player> candidates = new java.util.ArrayList<>();
        if (countCharmItems(attackerPlayer, item) > 0) {
            candidates.add(attackerPlayer);
        }
        for (Player nearby : attackerPlayer.level().getEntitiesOfClass(
                Player.class, attackerPlayer.getBoundingBox().inflate(5.0))) {
            if (!candidates.contains(nearby)) {
                candidates.add(nearby);
            }
        }

        for (Player owner : candidates) {
            if (countCharmItems(owner, item) == 0) continue;
            if (attacker != owner) {
                if (!isAllyAttacker(owner, attacker)) continue;
                if (attacker.distanceToSqr(owner) > 25.0) continue;
            }

            net.minecraft.core.Holder<MobEffect>[] effectCandidates = new net.minecraft.core.Holder[]{
                    ModEffects.SHOCK, ModEffects.BURN, ModEffects.WIND_SHEAR, ModEffects.BLEED
            };

            var targetData = target.getPersistentData();
            int offset = Math.floorMod(targetData.getInt("siren_cycle"), effectCandidates.length);

            boolean applied = false;
            for (int i = 0; i < effectCandidates.length; i++) {
                var candidate = effectCandidates[(offset + i) % effectCandidates.length];
                if (target.hasEffect(candidate)) continue;

                if (target.addEffect(new MobEffectInstance(candidate, 200, 0, true, true), owner)) {
                    targetData.putInt("siren_cycle", offset + 1);
                    applied = true;
                    break;
                }
            }

            if (!applied) {
                target.addEffect(new MobEffectInstance(ModEffects.SHOCK, 200, 0, true, true), owner);
                targetData.putInt("siren_cycle", offset + 1);
            }

            target.addEffect(new MobEffectInstance(ModEffects.SIREN_SONG, 200, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()), owner);
            break;
        }
    }

    // ===== 荣光属于凯撒 =====

    /** C + 右键：指定角色获得【军功】，佩戴者 +1 充能 */
    public static void castImperatorDesignate(Player player, int entityId) {
        if (!(player.level() instanceof ServerLevel level)) return;

        var item = Moditems.Ave_Imperator.get();
        if (countCharmItems(player, item) == 0) return;

        var entity = level.getEntity(entityId);
        if (!(entity instanceof net.minecraft.world.entity.LivingEntity target)) return;
        if (target == player) return;

        var data = player.getPersistentData();

        // 取消上一个目标
        if (data.hasUUID("imperator_target")) {
            var old = level.getEntity(data.getUUID("imperator_target"));
            if (old instanceof net.minecraft.world.entity.LivingEntity oldTarget) {
                oldTarget.removeEffect(ModEffects.PEERAGE);
                oldTarget.removeEffect(ModEffects.MILITARY_MERIT);
            }
        }

        data.putUUID("imperator_target", target.getUUID());

        target.addEffect(new MobEffectInstance(ModEffects.MILITARY_MERIT,
                MobEffectInstance.INFINITE_DURATION, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()), player);

        // 玻璃破碎音效 + 金黄色粒子
        level.playSound(null, target.getX(), target.getY(), target.getZ(),
                net.minecraft.sounds.SoundEvents.GLASS_BREAK,
                net.minecraft.sounds.SoundSource.PLAYERS, 1.0f, 1.2f);

        level.sendParticles(
                new net.minecraft.core.particles.DustParticleOptions(
                        new org.joml.Vector3f(1.0f, 0.85f, 0.2f), 1.4f),
                target.getX(), target.getY() + target.getBbHeight() * 0.5, target.getZ(),
                50, 0.5, 0.8, 0.5, 0.03);

        bumpItemInt(player, item, ModDataComponents.IMPERATOR_CHARGES.get(), 1, 8);
    }

    /** 每秒：军功升爵位 / 爵位刷新冷却 */
    private void onImperatorTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return;
        if (player.tickCount % 20 != 0) return;

        var item = Moditems.Ave_Imperator.get();
        if (countCharmItems(player, item) == 0) return;
        if (!(player.level() instanceof ServerLevel level)) return;

        var data = player.getPersistentData();
        if (!data.hasUUID("imperator_target")) return;

        var targetEntity = level.getEntity(data.getUUID("imperator_target"));
        if (!(targetEntity instanceof net.minecraft.world.entity.LivingEntity target) || !target.isAlive()) {
            data.remove("imperator_target");
            return;
        }

        if (!target.hasEffect(ModEffects.MILITARY_MERIT) && !target.hasEffect(ModEffects.PEERAGE)) {
            data.remove("imperator_target");
            return;
        }

        int charges = bumpItemInt(player, item, ModDataComponents.IMPERATOR_CHARGES.get(), 0, 8);

        // 充能 >= 6 且仍是军功 → 升为爵位 + 解除 debuff
        if (charges >= 6 && !target.hasEffect(ModEffects.PEERAGE)) {
            target.addEffect(new MobEffectInstance(ModEffects.PEERAGE,
                    MobEffectInstance.INFINITE_DURATION, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()), player);

            // 爵位视为同时持有军功
            target.addEffect(new MobEffectInstance(ModEffects.MILITARY_MERIT,
                    MobEffectInstance.INFINITE_DURATION, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()), player);

            for (var inst : new java.util.ArrayList<>(target.getActiveEffects())) {
                if (inst.getEffect().value().getCategory()
                        == net.minecraft.world.effect.MobEffectCategory.HARMFUL) {
                    target.removeEffect(inst.getEffect());
                }
            }
            return;
        }

        // 爵位 + 有饰品在冷却 + 充能 >= 6 → 刷新冷却并降回军功
        if (target.hasEffect(ModEffects.PEERAGE) && charges >= 6) {
            if (clearCurioCooldowns(target)) {
                bumpItemInt(player, item, ModDataComponents.IMPERATOR_CHARGES.get(), -6, 8);
                target.removeEffect(ModEffects.PEERAGE);
            }
        }
    }

    /** 清空目标的全部饰品冷却，返回是否有冷却被清掉 */
    private boolean clearCurioCooldowns(net.minecraft.world.entity.LivingEntity holder) {
        if (!(holder instanceof Player holderPlayer)) return false;

        var curiosOpt = CuriosApi.getCuriosInventory(holderPlayer);
        if (curiosOpt.isEmpty()) return false;

        boolean cleared = false;

        // 遍历所有饰品槽位（脖子、戒指、腰带……）
        for (var handler : curiosOpt.get().getCurios().values()) {
            var stacks = handler.getStacks();
            for (int i = 0; i < stacks.getSlots(); i++) {
                var stack = stacks.getStackInSlot(i);
                if (stack.isEmpty()) continue;

                if (holderPlayer.getCooldowns().isOnCooldown(stack.getItem())) {
                    holderPlayer.getCooldowns().removeCooldown(stack.getItem());
                    cleared = true;
                }
            }
        }
        return cleared;
    }

    /** 军功持有者攻击：佩戴者 +1 充能，并追加 60% 攻击力伤害 */
    private void onImperatorAllyHit(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        var victim = event.getEntity();
        if (victim.level().isClientSide()) return;

        if (!(event.getSource().getEntity() instanceof net.minecraft.world.entity.LivingEntity attacker)) return;
        if (attacker == victim) return;
        if (!attacker.hasEffect(ModEffects.MILITARY_MERIT)) return;

        var data = attacker.getPersistentData();
        if (!data.hasUUID("imperator_owner")) return;
        if (!(attacker.level() instanceof ServerLevel level)) return;

        Player owner = level.getPlayerByUUID(data.getUUID("imperator_owner"));
        if (owner == null) return;

        var item = Moditems.Ave_Imperator.get();
        if (countCharmItems(owner, item) == 0) return;

        bumpItemInt(owner, item, ModDataComponents.IMPERATOR_CHARGES.get(), 1, 8);
        if (hasLinkage(owner, 10)) {
            bumpItemInt(owner, item, ModDataComponents.IMPERATOR_CHARGES.get(), 1, 8);
        }

        float atk = (float) owner.getAttributeValue(
                net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE);
        hurtThroughArmor(victim, atk * 0.60f, owner);
    }

    /** 爵位：攻击无视目标 10% 护甲 */
    private void onImperatorArmorPen(net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent event) {
        if (event.getSource().is(net.minecraft.tags.DamageTypeTags.BYPASSES_ARMOR)) return;   // 真实伤害不需要穿透补偿
        var target = event.getEntity();
        if (target.level().isClientSide()) return;

        if (!(event.getSource().getEntity() instanceof net.minecraft.world.entity.LivingEntity attacker)) return;
        if (!attacker.hasEffect(ModEffects.PEERAGE)) return;
        if (attacker == target) return;

        float fullArmor = (float) target.getAttributeValue(
                net.minecraft.world.entity.ai.attributes.Attributes.ARMOR);
        if (fullArmor <= 0.0f) return;

        float toughness = (float) target.getAttributeValue(
                net.minecraft.world.entity.ai.attributes.Attributes.ARMOR_TOUGHNESS);

        float afterArmor = net.minecraft.world.damagesource.CombatRules.getDamageAfterAbsorb(
                target, event.getAmount(), event.getSource(), fullArmor * 0.9f, toughness);
        float needed = solveOriginalDamage(target, event.getSource(), afterArmor, fullArmor, toughness);
        event.setAmount(Math.max(needed, 0.0f));
    }

    /** 军功/爵位结束 → 移除攻击力修饰符 */
    private void onImperatorEffectRemoved(net.neoforged.neoforge.event.entity.living.MobEffectEvent.Remove event) {
        var inst = event.getEffectInstance();
        if (inst == null) return;
        var effect = inst.getEffect().value();
        if (effect != ModEffects.MILITARY_MERIT.value() && effect != ModEffects.PEERAGE.value()) return;
        clearImperatorBonus(event.getEntity());
    }

    /** 军功/爵位到期 → 移除攻击力修饰符 */
    private void onImperatorEffectExpired(net.neoforged.neoforge.event.entity.living.MobEffectEvent.Expired event) {
        var inst = event.getEffectInstance();
        if (inst == null) return;
        var effect = inst.getEffect().value();
        if (effect != ModEffects.MILITARY_MERIT.value() && effect != ModEffects.PEERAGE.value()) return;
        clearImperatorBonus(event.getEntity());
    }

    private static void clearImperatorBonus(net.minecraft.world.entity.LivingEntity entity) {
        var attr = entity.getAttribute(
                net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE);
        if (attr == null) return;
        attr.removeModifier(net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(
                MOD_ID, "imperator_merit_bonus"));
    }

    // ===== 今夜与我同行 =====

    private static float getEveyHp(Player player) {
        return player.getPersistentData().getFloat("evey_hp");
    }

    private static float getEveyMax(Player player) {
        return player.getPersistentData().getFloat("evey_max");
    }

    private static void setEveyHp(Player player, float hp) {
        player.getPersistentData().putFloat("evey_hp", Math.max(0.0f, hp));
        mirrorEvey(player);
    }

    private static int getEssence(Player player) {
        return bumpItemInt(player, Moditems.With_Me_This_Night.get(),
                ModDataComponents.EVERNIGHT_ESSENCE.get(), 0, 99);
    }

    private static void addEssence(Player player, int delta) {
        bumpItemInt(player, Moditems.With_Me_This_Night.get(),
                ModDataComponents.EVERNIGHT_ESSENCE.get(), delta, 99);
        mirrorEvey(player);
    }

    private static void mirrorEvey(Player player) {
        var data = player.getPersistentData();
        float hp = data.getFloat("evey_hp");
        float max = data.getFloat("evey_max");

        var curiosOpt = CuriosApi.getCuriosInventory(player);
        if (curiosOpt.isEmpty()) return;
        var handlerOpt = curiosOpt.get().getStacksHandler("charm");
        if (handlerOpt.isEmpty()) return;

        var stacks = handlerOpt.get().getStacks();
        for (int i = 0; i < stacks.getSlots(); i++) {
            var stack = stacks.getStackInSlot(i);
            if (!stack.is(Moditems.With_Me_This_Night.get())) continue;
            stack.set(ModDataComponents.EVEY_HP.get(), hp);
            stack.set(ModDataComponents.EVEY_MAX.get(), max);
        }
    }

    /** 召唤/刷新忆灵「长夜」 */
    private static void summonEvey(Player player) {
        if (!(player.level() instanceof ServerLevel level)) return;

        float max = player.getMaxHealth() * 0.50f;
        player.getPersistentData().putFloat("evey_max", max);
        setEveyHp(player, max);

        level.sendParticles(
                new net.minecraft.core.particles.DustParticleOptions(
                        new org.joml.Vector3f(0.6f, 0.95f, 1.0f), 1.4f),
                player.getX(), player.getY() + 1.0, player.getZ(), 40, 1.0, 1.0, 1.0, 0.03);
    }

    /** 攻击：长夜辅助攻击 / 忆质爆发 */
    private void onEveyAttack(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        var source = event.getSource();
        if (!(source.getEntity() instanceof Player player)) return;
        if (source.getEntity() == event.getEntity()) return;
        if (!(event.getEntity() instanceof net.minecraft.world.entity.LivingEntity target)) return;
        if (target.isDeadOrDying()) return;
        if (player.level().isClientSide()) return;
        if (!(player.level() instanceof ServerLevel serverLevel)) return;
        if (countCharmItems(player, Moditems.With_Me_This_Night.get()) == 0) return;

        float ownerMax = player.getMaxHealth();

        // 不在场 → 召唤（冷却中不召唤，也不触发辅助攻击）
        if (getEveyHp(player) <= 0.0f) {
            if (serverLevel.getGameTime() < player.getPersistentData().getLong("evey_cooldown")) {
                return;
            }
            summonEvey(player);
        }

        int essence = getEssence(player);
        double cx = target.getX(), cy = target.getY(), cz = target.getZ();

        // 忆质 >= 16 且身上没有 debuff → 终结爆发
        boolean noDebuff = true;
        for (var inst : player.getActiveEffects()) {
            if (inst.getEffect().value().getCategory()
                    == net.minecraft.world.effect.MobEffectCategory.HARMFUL) {
                noDebuff = false;
                break;
            }
        }

        if (essence >= 16 && noDebuff) {
            float perPoint = ownerMax * 0.12f;
            hurtThroughArmor(target, perPoint * essence, player);

            for (var other : serverLevel.getEntitiesOfClass(
                    net.minecraft.world.entity.LivingEntity.class,
                    new net.minecraft.world.phys.AABB(cx - 5, cy - 5, cz - 5, cx + 5, cy + 5, cz + 5))) {
                if (!other.isAlive()) continue;
                if (other == target || other == player) continue;
                if (other.distanceToSqr(cx, cy, cz) > 25.0) continue;
                if (other instanceof Player) continue;
                if (other instanceof net.minecraft.world.entity.OwnableEntity ownable
                        && ownable.getOwner() != null) continue;

                hurtThroughArmor(other, ownerMax * 0.06f * essence, player);
            }

            // 红色粒子
            serverLevel.sendParticles(
                    new net.minecraft.core.particles.DustParticleOptions(
                            new org.joml.Vector3f(1.0f, 0.15f, 0.15f), 1.6f),
                    cx, cy + 1.0, cz, 120, 5.0, 2.5, 5.0, 0.05);

            // 消耗全部忆质 + 长夜消失 + 20 秒冷却
            bumpItemInt(player, Moditems.With_Me_This_Night.get(),
                    ModDataComponents.EVERNIGHT_ESSENCE.get(), -essence, 99);
            setEveyHp(player, 0.0f);
            player.getPersistentData().putLong("evey_cooldown", serverLevel.getGameTime() + 400);
            player.getCooldowns().addCooldown(Moditems.With_Me_This_Night.get(), 400);
            mirrorEvey(player);
            return;
        }

        // 常规辅助攻击：50% 上限 + 每 4 点忆质 10%
        float damage = ownerMax * 0.50f + (essence / 4) * ownerMax * 0.10f;
        hurtThroughArmor(target, damage, player);

        serverLevel.sendParticles(
                new net.minecraft.core.particles.DustParticleOptions(
                        new org.joml.Vector3f(0.6f, 0.95f, 1.0f), 1.4f),
                cx, cy + 1.0, cz, 30, 0.6, 0.8, 0.6, 0.03);

        addEssence(player, 1);
    }

    /** 佩戴者受伤：75% 由「长夜」承担 */
    private void onEveyGuard(net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent event) {
        if (!(event.getEntity() instanceof Player player)) return;
        if (player.level().isClientSide()) return;
        if (countCharmItems(player, Moditems.With_Me_This_Night.get()) == 0) return;
        if (getEveyHp(player) <= 0.0f) return;
        if (player.getRandom().nextFloat() >= 0.75f) return;

        float damage = event.getAmount();
        if (damage <= 0.0f) return;

        event.setAmount(0.0f);

        float remain = getEveyHp(player) - damage;
        if (remain > 0.0f) {
            setEveyHp(player, remain);
        } else {
            setEveyHp(player, 0.0f);
            if (player.level() instanceof ServerLevel level) {
                player.getPersistentData().putLong("evey_cooldown", level.getGameTime() + 400);
                player.getCooldowns().addCooldown(Moditems.With_Me_This_Night.get(), 400);
            }
        }
    }

    /** 佩戴者或长夜失血：获得暴伤强化 + 2 点忆质 */
    private void onEveyHurt(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        if (!(event.getEntity() instanceof Player player)) return;
        if (player.level().isClientSide()) return;
        if (event.getNewDamage() <= 0.0f) return;
        if (countCharmItems(player, Moditems.With_Me_This_Night.get()) == 0) return;

        player.addEffect(new MobEffectInstance(ModEffects.EVERNIGHT_CRIT_DMG, 200, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));
        addEssence(player, 2);
    }

    /** 每秒：忆质 >= 16 解 debuff + 免疫；镜像数据 */
    private void onEveyTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return;
        if (player.tickCount % 20 != 0) return;
        if (countCharmItems(player, Moditems.With_Me_This_Night.get()) == 0) return;

        mirrorEvey(player);

        if (getEssence(player) >= 16 || player.hasEffect(ModEffects.DARKEST_RIDDLE)) {
            for (var inst : new java.util.ArrayList<>(player.getActiveEffects())) {
                if (inst.getEffect().value().getCategory()
                        == net.minecraft.world.effect.MobEffectCategory.HARMFUL) {
                    player.removeEffect(inst.getEffect());
                }
            }
        }
    }

    /** 忆质 >= 16 或处于至暗之谜 → 免疫 debuff */
    private void onEveyDebuffImmune(net.neoforged.neoforge.event.entity.living.MobEffectEvent.Applicable event) {
        var entity = event.getEntity();
        if (entity.level().isClientSide()) return;
        if (entity.level().isClientSide()) return;
        if (event.getEffectInstance().getEffect().value().getCategory()
                != net.minecraft.world.effect.MobEffectCategory.HARMFUL) return;

        boolean immune = entity.hasEffect(ModEffects.DARKEST_RIDDLE);
        if (!immune && entity instanceof Player p
                && countCharmItems(p, Moditems.With_Me_This_Night.get()) > 0
                && getEssence(p) >= 16) {
            immune = true;
        }

        if (immune) {
            event.setResult(net.neoforged.neoforge.event.entity.living.MobEffectEvent.Applicable.Result.DO_NOT_APPLY);
        }
    }

    /** C + 右键：极夜之约 */
    public static void castEveySummon(Player player) {
        if (!(player.level() instanceof ServerLevel level)) return;
        if (countCharmItems(player, Moditems.With_Me_This_Night.get()) == 0) return;

        // 消耗 10% 当前生命
        player.setHealth(Math.max(1.0f, player.getHealth() - player.getHealth() * 0.10f));

        // 清冷却
        player.getPersistentData().putLong("evey_cooldown", 0L);
        player.getCooldowns().removeCooldown(Moditems.With_Me_This_Night.get());

        boolean already = getEveyHp(player) > 0.0f;
        if (already) {
            float max = getEveyMax(player);
            setEveyHp(player, Math.min(max, getEveyHp(player) + max * 0.50f));
        } else {
            summonEvey(player);
        }

        // 团队暴伤强化
        player.addEffect(new MobEffectInstance(ModEffects.EVERNIGHT_TEAM_CRIT_DMG, 200, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));
        for (var ally : getAllies(player, 5.0)) {
            if (ally == player) continue;
            if (ally.distanceToSqr(player) > 25.0) continue;
            ally.addEffect(new MobEffectInstance(ModEffects.EVERNIGHT_TEAM_CRIT_DMG, 200, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()), player);
        }

        // 忆质
        addEssence(player, 2);
        if (player.hasEffect(ModEffects.DARKEST_RIDDLE)) {
            addEssence(player, 12);
        }

        float ownerMax = player.getMaxHealth();
        double cx = player.getX(), cy = player.getY(), cz = player.getZ();

        // 范围 200% 上限伤害 + 红色粒子
        for (var other : level.getEntitiesOfClass(
                net.minecraft.world.entity.LivingEntity.class,
                new net.minecraft.world.phys.AABB(cx - 5, cy - 5, cz - 5, cx + 5, cy + 5, cz + 5))) {
            if (!other.isAlive()) continue;
            if (other == player) continue;
            if (other.distanceToSqr(cx, cy, cz) > 25.0) continue;
            if (other instanceof Player) continue;
            if (other instanceof net.minecraft.world.entity.OwnableEntity ownable
                    && ownable.getOwner() != null) continue;

            hurtThroughArmor(other, ownerMax * 2.0f, player);
        }

        level.sendParticles(
                new net.minecraft.core.particles.DustParticleOptions(
                        new org.joml.Vector3f(0.9f, 0.1f, 0.1f), 1.6f),
                cx, cy + 1.0, cz, 150, 5.0, 2.0, 5.0, 0.05);

        // 至暗之谜
        player.addEffect(new MobEffectInstance(ModEffects.DARKEST_RIDDLE, 200, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));
    }

    /** 长夜在场 → 佩戴者伤害 +50%（至暗之谜再 +60%）；至暗之谜范围内敌人受伤 +30% */
    private void onEveyDamageBonus(net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent event) {
        var victim = event.getEntity();
        if (victim.level().isClientSide()) return;

        // 佩戴者增伤
        if (event.getSource().getEntity() instanceof Player attacker
                && countCharmItems(attacker, Moditems.With_Me_This_Night.get()) > 0) {
            float mult = 1.0f;
            if (getEveyHp(attacker) > 0.0f) mult *= 1.50f;
            if (attacker.hasEffect(ModEffects.DARKEST_RIDDLE)) mult *= 1.60f;

            if (mult > 1.0f) event.setAmount(event.getAmount() * mult);
        }

        // 至暗之谜：范围敌人受伤 +30%
        for (Player holder : victim.level().getEntitiesOfClass(
                Player.class, victim.getBoundingBox().inflate(5.0))) {
            if (!holder.hasEffect(ModEffects.DARKEST_RIDDLE)) continue;
            if (victim == holder) continue;
            if (victim.distanceToSqr(holder) > 25.0) continue;
            if (victim instanceof Player p && getAllies(holder, 5.0).contains(p)) continue;

            event.setAmount(event.getAmount() * 1.30f);
            break;
        }
    }

    // ===== 生生之德，品物流形 =====

    /** 发放护盾（伤害吸收，可与已有护盾叠加） */
    /** Tonal Resonance: persistent aura for allies within 5 blocks (also grants Phainon). */
    private void onTonalResonanceTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return;
        if (player.tickCount % 20 != 0) return;
        if (countCharmItems(player, Moditems.Tonal_Resonance.get()) == 0) return;

        for (var ally : getAllies(player, 5.0)) {
            if (ally == player) continue;
            if (ally.distanceToSqr(player) > 25.0) continue;

            notifyAllyBenefit(player, ally);
        }
    }
    /** Ally gained a non-effect benefit (attribute buff etc.) from a Chimera curio: grant Phainon + 1 Ember. */
    public static void notifyAllyBenefit(Player owner, net.minecraft.world.entity.LivingEntity target) {
        if (owner == target) return;
        if (!(target instanceof Player targetPlayer)) return;
        if (targetPlayer.level().isClientSide()) return;
        if (countCharmItems(targetPlayer, Moditems.Pyric_Corpus.get()) == 0) return;
        if (targetPlayer.hasEffect(ModEffects.KHASLANA)) return;

        long now = targetPlayer.level().getGameTime();
        var data = targetPlayer.getPersistentData();

        long last = data.getLong("pyric_benefit_last");
        if (now - last < 20) return;
        data.putLong("pyric_benefit_last", now);

        bumpItemInt(targetPlayer, Moditems.Pyric_Corpus.get(),
                ModDataComponents.PYRIC_EMBERS.get(), 1, 15);

        targetPlayer.addEffect(new MobEffectInstance(ModEffects.PHAINON_CRIT_DMG, 300, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()), owner);
    }

    /** True when the effect belongs to this mod. */
    private static boolean isChimeraEffect(MobEffectInstance instance) {
        if (instance == null) return false;
        var key = net.minecraft.core.registries.BuiltInRegistries.MOB_EFFECT.getKey(instance.getEffect().value());
        return key != null && MOD_ID.equals(key.getNamespace());
    }

    /** Find a nearby ally player wearing any Chimera curio (aura fallback). */
    private static net.minecraft.world.entity.LivingEntity findNearbyAllyWithChimeraCurio(Player player) {
        for (var ally : getAllies(player, 5.0)) {
            if (ally == player) continue;
            if (ally.distanceToSqr(player) > 25.0) continue;

            var allyCurios = CuriosApi.getCuriosInventory(ally);
            if (allyCurios.isEmpty()) continue;

            for (var handler : allyCurios.get().getCurios().values()) {
                var stacks = handler.getStacks();
                for (int i = 0; i < stacks.getSlots(); i++) {
                    var stack = stacks.getStackInSlot(i);
                    if (stack.isEmpty()) continue;
                    var id = net.minecraft.core.registries.BuiltInRegistries.ITEM.getKey(stack.getItem());
                    if (id != null && MOD_ID.equals(id.getNamespace())) return ally;
                }
            }
        }
        return null;
    }
    /** Shield grant (absorption, stacks with existing shield). */
    private static void grantShield(net.minecraft.world.entity.LivingEntity entity, float amount, int ticks) {
        if (entity.level().isClientSide() || amount <= 0.0f) return;

        float total = entity.getAbsorptionAmount() + amount;
        int amp = Math.max(0, (int) Math.ceil(total / 4.0f) - 1);

        entity.addEffect(new MobEffectInstance(
                net.minecraft.world.effect.MobEffects.ABSORPTION, ticks, amp, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));
        entity.setAbsorptionAmount(total);
    }
    /** 把龙灵状态镜像到物品（tooltip 显示） */
    private static void mirrorDragonSpirit(Player player) {
        int state = player.getPersistentData().getBoolean("dragon_spirit") ? 1 : 0;

        var curiosOpt = CuriosApi.getCuriosInventory(player);
        if (curiosOpt.isEmpty()) return;
        var handlerOpt = curiosOpt.get().getStacksHandler("charm");
        if (handlerOpt.isEmpty()) return;

        var stacks = handlerOpt.get().getStacks();
        for (int i = 0; i < stacks.getSlots(); i++) {
            var stack = stacks.getStackInSlot(i);
            if (!stack.is(Moditems.Of_Virtue_Forms_Unfold.get())) continue;
            stack.set(ModDataComponents.DRAGON_SPIRIT.get(), state);
        }
    }

    /** C + 右键：指定同袍 + 护盾 + 召唤龙灵 */
    public static void castComradeDesignate(Player player, int entityId) {
        if (!(player.level() instanceof ServerLevel level)) return;

        var item = Moditems.Of_Virtue_Forms_Unfold.get();
        if (countCharmItems(player, item) == 0) return;

        var entity = level.getEntity(entityId);
        if (!(entity instanceof net.minecraft.world.entity.LivingEntity target)) return;
        if (target == player) return;

        var data = player.getPersistentData();

        // 取消上一个同袍
        if (data.hasUUID("comrade_target")) {
            var old = level.getEntity(data.getUUID("comrade_target"));
            if (old instanceof net.minecraft.world.entity.LivingEntity oldTarget) {
                oldTarget.removeEffect(ModEffects.COMRADE);
            }
        }

        data.putUUID("comrade_target", target.getUUID());
        target.addEffect(new MobEffectInstance(ModEffects.COMRADE,
                MobEffectInstance.INFINITE_DURATION, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()), player);

        // 金黄色粒子 + 铁砧落地音效
        level.sendParticles(
                new net.minecraft.core.particles.DustParticleOptions(
                        new org.joml.Vector3f(1.0f, 0.85f, 0.2f), 1.4f),
                target.getX(), target.getY() + target.getBbHeight() * 0.5, target.getZ(),
                60, 0.6, 0.8, 0.6, 0.03);

        level.playSound(null, target.getX(), target.getY(), target.getZ(),
                net.minecraft.sounds.SoundEvents.ANVIL_LAND,
                net.minecraft.sounds.SoundSource.PLAYERS, 1.0f, 1.2f);

        // 护盾：佩戴者 + 5 格内队友
        float shield = (float) player.getAttributeValue(
                net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE) * 0.20f + 40.0f;

        if (hasLinkage(player, 12)) shield *= 1.5f;

        grantShield(player, shield, 300);
        for (var ally : getAllies(player, 5.0)) {
            if (ally == player) continue;
            if (ally.distanceToSqr(player) > 25.0) continue;
            grantShield(ally, shield, 300);
        }

        // 召唤龙灵
        data.putBoolean("dragon_spirit", true);
        mirrorDragonSpirit(player);
    }

    /** 同袍获得 debuff：龙灵进入 16 秒冷却 + 净化 + 护盾 */
    private void onComradeDebuff(net.neoforged.neoforge.event.entity.living.MobEffectEvent.Applicable event) {
        var entity = event.getEntity();
        if (entity.level().isClientSide()) return;
        if (!entity.hasEffect(ModEffects.COMRADE)) return;

        if (event.getEffectInstance().getEffect().value().getCategory()
                != net.minecraft.world.effect.MobEffectCategory.HARMFUL) return;

        // 找佩戴者
        var data = entity.getPersistentData();
        if (!data.hasUUID("comrade_owner")) return;
        if (!(entity.level() instanceof ServerLevel level)) return;

        Player owner = level.getPlayerByUUID(data.getUUID("comrade_owner"));
        if (owner == null) return;

        var item = Moditems.Of_Virtue_Forms_Unfold.get();
        if (countCharmItems(owner, item) == 0) return;

        var ownerData = owner.getPersistentData();
        if (!ownerData.getBoolean("dragon_spirit")) return;                              // 龙灵不在场
        if (level.getGameTime() < ownerData.getLong("dragon_cooldown")) return;          // 冷却中

        // 龙灵进入 16 秒冷却
        ownerData.putLong("dragon_cooldown", level.getGameTime() + 320);
        ownerData.putBoolean("dragon_spirit", false);
        owner.getCooldowns().addCooldown(item, 320);
        mirrorDragonSpirit(owner);

        // 净化 1 个 debuff：同袍 + 其 5 格内队友
        cleanseOneHarmful(entity);
        for (var ally : getAllies(owner, 5.0)) {
            if (ally == entity) continue;
            if (entity.distanceToSqr(ally) > 25.0) continue;
            cleanseOneHarmful(ally);
        }

        // 护盾
        float shield = (float) owner.getAttributeValue(
                net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE) * 0.10f + 20.0f;

        if (hasLinkage(owner, 12)) shield *= 1.5f;

        grantShield(entity, shield, 300);
        for (var ally : getAllies(owner, 5.0)) {
            if (ally == entity) continue;
            if (entity.distanceToSqr(ally) > 25.0) continue;
            grantShield(ally, shield, 300);
        }

        // 顺带免疫这一次的 debuff
        event.setResult(net.neoforged.neoforge.event.entity.living.MobEffectEvent.Applicable.Result.DO_NOT_APPLY);
    }

    /** 移除目标身上 1 个负面效果 */
    private void cleanseOneHarmful(net.minecraft.world.entity.LivingEntity entity) {
        for (var inst : new java.util.ArrayList<>(entity.getActiveEffects())) {
            if (inst.getEffect().value().getCategory()
                    == net.minecraft.world.effect.MobEffectCategory.HARMFUL) {
                entity.removeEffect(inst.getEffect());
                return;
            }
        }
    }

    // ===== 此身为炬 =====

    private static int getEmbers(Player player) {
        return bumpItemInt(player, Moditems.Pyric_Corpus.get(),
                ModDataComponents.PYRIC_EMBERS.get(), 0, 15);
    }

    private static int getWounds(Player player) {
        return bumpItemInt(player, Moditems.Pyric_Corpus.get(),
                ModDataComponents.KHASLANA_WOUNDS.get(), 0, 9999);
    }

    /** 攻击：叠火种 + 300%/120% 伤害；变身中则攻击后回血 */
    private void onPyricAttack(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        var source = event.getSource();
        if (!(source.getEntity() instanceof Player player)) return;
        if (source.getEntity() == event.getEntity()) return;
        if (!(event.getEntity() instanceof net.minecraft.world.entity.LivingEntity target)) return;
        if (target.isDeadOrDying()) return;
        if (player.level().isClientSide()) return;
        if (!(player.level() instanceof ServerLevel serverLevel)) return;
        if (countCharmItems(player, Moditems.Pyric_Corpus.get()) == 0) return;

        float attack = (float) player.getAttributeValue(
                net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE);

        // 变身中：攻击获得 2 点毁伤、250% 主目标 + 75% 2 格内，并回复 20% 上限
        if (player.hasEffect(ModEffects.KHASLANA)) {
            bumpItemInt(player, Moditems.Pyric_Corpus.get(),
                    ModDataComponents.KHASLANA_WOUNDS.get(), 2, 9999);

            hurtThroughArmor(target, attack * 2.50f, player);
            pyricHitParticles(serverLevel, target);

            double cx = target.getX(), cy = target.getY(), cz = target.getZ();
            for (var other : serverLevel.getEntitiesOfClass(
                    net.minecraft.world.entity.LivingEntity.class,
                    new net.minecraft.world.phys.AABB(cx - 2, cy - 2, cz - 2, cx + 2, cy + 2, cz + 2))) {
                if (!other.isAlive()) continue;
                if (other == target || other == player) continue;
                if (other.distanceToSqr(cx, cy, cz) > 4.0) continue;
                if (other instanceof Player) continue;
                if (other instanceof net.minecraft.world.entity.OwnableEntity ownable
                        && ownable.getOwner() != null) continue;

                hurtThroughArmor(other, attack * 0.75f, player);
                pyricHitParticles(serverLevel, other);
            }

            player.heal(player.getMaxHealth() * 0.20f);
            return;
        }

        bumpItemInt(player, Moditems.Pyric_Corpus.get(),
                ModDataComponents.PYRIC_EMBERS.get(), 2, 15);

        // 300% 主目标
        hurtThroughArmor(target, attack * 3.0f, player);

        // 120% 2 格内
        double cx = target.getX(), cy = target.getY(), cz = target.getZ();
        for (var other : serverLevel.getEntitiesOfClass(
                net.minecraft.world.entity.LivingEntity.class,
                new net.minecraft.world.phys.AABB(cx - 2, cy - 2, cz - 2, cx + 2, cy + 2, cz + 2))) {
            if (!other.isAlive()) continue;
            if (other == target || other == player) continue;
            if (other.distanceToSqr(cx, cy, cz) > 4.0) continue;
            if (other instanceof Player) continue;
            if (other instanceof net.minecraft.world.entity.OwnableEntity ownable
                    && ownable.getOwner() != null) continue;

            hurtThroughArmor(other, attack * 1.20f, player);
        }
    }

    /** 受伤/被施加效果：+1 火种；队友给的则获得【白厄·爆伤强化】 */
    private void onPyricHurt(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        if (!(event.getEntity() instanceof Player player)) return;
        if (player.level().isClientSide()) return;
        if (event.getNewDamage() <= 0.0f) return;
        if (countCharmItems(player, Moditems.Pyric_Corpus.get()) == 0) return;

        // 变身中：受伤叠【弑魂之炽】
        if (player.hasEffect(ModEffects.KHASLANA)) {
            MobEffectInstance blaze = player.getEffect(ModEffects.SOUL_BLAZE);
            int level = blaze == null ? 1 : blaze.getAmplifier() + 2;
            player.addEffect(new MobEffectInstance(ModEffects.SOUL_BLAZE, 600, Math.min(level - 1, 9), false, false));
            return;
        }

        bumpItemInt(player, Moditems.Pyric_Corpus.get(),
                ModDataComponents.PYRIC_EMBERS.get(), 1, 15);

        // 队友造成 → 白厄暴伤强化
        var srcEntity = event.getSource().getEntity();
        if (srcEntity instanceof Player ally && ally != player && getAllies(player, 5.0).contains(ally)) {
            player.addEffect(new MobEffectInstance(ModEffects.PHAINON_CRIT_DMG, 300, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));
        }
    }

    /** C + 右键：变身卡厄斯兰那 */
    public static void castKhaslana(Player player) {
        if (!(player.level() instanceof ServerLevel level)) return;
        if (countCharmItems(player, Moditems.Pyric_Corpus.get()) == 0) return;
        if (player.hasEffect(ModEffects.KHASLANA)) return;
        if (getEmbers(player) < 12) return;

        int embersBefore = getEmbers(player);
        if (hasLinkage(player, 8) && embersBefore > 12) {
            player.getPersistentData().putFloat("hearts_ruin_crit",
                    Math.min(embersBefore - 12, 15) * 0.12f);
        } else {
            player.getPersistentData().putFloat("hearts_ruin_crit", 0.0f);
        }

        bumpItemInt(player, Moditems.Pyric_Corpus.get(),
                ModDataComponents.PYRIC_EMBERS.get(), -12, 15);

        player.getPersistentData().putBoolean("hearts_ruin_bonus_done", false);

        if (hasLinkage(player, 8)) {
            player.addEffect(new MobEffectInstance(ModEffects.ETERNAL_BURNING,
                    MobEffectInstance.INFINITE_DURATION, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));
        }

        player.addEffect(new MobEffectInstance(ModEffects.KHASLANA,
                MobEffectInstance.INFINITE_DURATION, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));

        // 4 点毁伤 + 1 级弑魂之炽
        bumpItemInt(player, Moditems.Pyric_Corpus.get(),
                ModDataComponents.KHASLANA_WOUNDS.get(), 4, 9999);
        player.addEffect(new MobEffectInstance(ModEffects.SOUL_BLAZE, 600, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));

        // 7 格内生物数量 × 8 点毁伤
        int near = 0;
        for (var other : level.getEntitiesOfClass(
                net.minecraft.world.entity.LivingEntity.class,
                player.getBoundingBox().inflate(7.0))) {
            if (!other.isAlive() || other == player) continue;
            if (other.distanceToSqr(player) > 49.0) continue;
            if (other instanceof Player) continue;
            if (other instanceof net.minecraft.world.entity.OwnableEntity ownable
                    && ownable.getOwner() != null) continue;
            near++;
        }
        if (near > 0) {
            bumpItemInt(player, Moditems.Pyric_Corpus.get(),
                    ModDataComponents.KHASLANA_WOUNDS.get(), near * 8, 9999);
        }

        // 粒子（黄/金/黑）
        khaslanaBurst(level, player, 1.0f, 0.85f, 0.2f);
        level.playSound(null, player.getX(), player.getY(), player.getZ(),
                net.minecraft.sounds.SoundEvents.WARDEN_ROAR,
                net.minecraft.sounds.SoundSource.PLAYERS, 1.5f, 0.9f);
    }

    /** 变身结束粒子：四周向佩戴者收拢，最后化作一点消散（变身的反向） */
    private static void khaslanaImplode(ServerLevel level, Player player, float r, float g, float b) {
        final int steps = 60;   // 每 tick 一帧，共 3 秒

        var main = new net.minecraft.core.particles.DustParticleOptions(
                new org.joml.Vector3f(r, g, b), 2.4f);
        var dark = new net.minecraft.core.particles.DustParticleOptions(
                new org.joml.Vector3f(0.05f, 0.05f, 0.05f), 2.4f);

        for (int i = 0; i < steps; i++) {
            final int step = i;

            later(level, i, () -> {
                if (!player.isAlive()) return;

                double t = step / (double) (steps - 1);
                double radius = 8.0 - t * 7.4;

                double density = 1.0;
                if (t > 0.85) density = 1.0 - (t - 0.85) / 0.15;
                if (density <= 0.0) return;

                double x = player.getX();
                double y = player.getY() + player.getBbHeight() * 0.5;
                double z = player.getZ();

                // 外圈向内收拢
                int amount = (int) ((90 + 250 * t) * density);
                level.sendParticles(main, x, y, z, amount, radius, radius * 0.9, radius, 0.02);
                level.sendParticles(dark, x, y, z, amount / 2, radius, radius * 0.9, radius, 0.02);

                // 贴身层：每 tick 补一次，保证人走到哪都裹在粒子里
                int body = (int) (70 * density);
                level.sendParticles(main, x, y, z, body, 0.9, 1.2, 0.9, 0.02);
                level.sendParticles(dark, x, y, z, body * 2 / 3, 0.9, 1.2, 0.9, 0.02);

                level.sendParticles(net.minecraft.core.particles.ParticleTypes.END_ROD,
                        x, y, z, (int) (8 * density), radius * 0.5, radius * 0.5, radius * 0.5, 0.02);
                level.sendParticles(net.minecraft.core.particles.ParticleTypes.SOUL_FIRE_FLAME,
                        x, y, z, (int) (6 * density), radius * 0.5, radius * 0.5, radius * 0.5, 0.02);

                if (step % 10 == 0) {
                    level.playSound(null, x, y, z,
                            net.minecraft.sounds.SoundEvents.WARDEN_ROAR,
                            net.minecraft.sounds.SoundSource.PLAYERS,
                            0.7f, 0.6f + (float) t * 1.0f);
                }
            });
        }
    }

    /** 变身粒子：先在整个身体周围聚成能量球，再 3 秒内向四周炸散并逐渐变淡 */
    private static void khaslanaBurst(ServerLevel level, Player player, float r, float g, float b) {
        final int steps = 60;   // 每 tick 一帧，共 3 秒

        var main = new net.minecraft.core.particles.DustParticleOptions(
                new org.joml.Vector3f(r, g, b), 2.4f);
        var dark = new net.minecraft.core.particles.DustParticleOptions(
                new org.joml.Vector3f(0.05f, 0.05f, 0.05f), 2.4f);

        for (int i = 0; i < steps; i++) {
            final int step = i;

            later(level, i, () -> {
                if (!player.isAlive()) return;

                double t = step / (double) (steps - 1);
                double radius = 0.6 + t * 7.4;
                double density = 1.0 - 0.70 * t;

                double x = player.getX();
                double y = player.getY() + player.getBbHeight() * 0.5;
                double z = player.getZ();

                // 外层能量壳
                int amount = (int) (260 * density);
                level.sendParticles(main, x, y, z, amount, radius, radius * 0.9, radius, 0.30);
                level.sendParticles(dark, x, y, z, amount / 2, radius, radius * 0.9, radius, 0.30);

                // 贴身层：每 tick 补一次，人走到哪粒子跟到哪
                int body = (int) (110 * density);
                level.sendParticles(main, x, y, z, body, 0.9, 1.3, 0.9, 0.02);
                level.sendParticles(dark, x, y, z, body * 2 / 3, 0.9, 1.3, 0.9, 0.02);

                // 能量四射
                level.sendParticles(net.minecraft.core.particles.ParticleTypes.END_ROD,
                        x, y, z, (int) (10 * density), radius * 0.6, radius * 0.6, radius * 0.6, 0.45);
                level.sendParticles(net.minecraft.core.particles.ParticleTypes.SOUL_FIRE_FLAME,
                        x, y, z, (int) (8 * density), radius * 0.6, radius * 0.6, radius * 0.6, 0.25);

                if (step % 10 == 0) {
                    level.playSound(null, x, y, z,
                            net.minecraft.sounds.SoundEvents.WARDEN_ROAR,
                            net.minecraft.sounds.SoundSource.PLAYERS,
                            0.8f, 1.6f - (float) t);
                }
            });
        }
    }
    /** 卡厄斯兰那：护甲穿透 + 弑魂减伤与反击 */
    private void onKhaslanaGuard(net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent event) {
        if (!(event.getEntity() instanceof Player player)) return;
        if (player.level().isClientSide()) return;
        if (!player.hasEffect(ModEffects.KHASLANA)) return;
        if (!(player.level() instanceof ServerLevel serverLevel)) return;

        // 减伤：每级 75%，上限 95%
        MobEffectInstance blaze = player.getEffect(ModEffects.SOUL_BLAZE);
        int level = blaze == null ? 0 : blaze.getAmplifier() + 1;
        if (level > 0) {
            float reduction = Math.min(0.95f, 0.75f * level);
            event.setAmount(event.getAmount() * (1.0f - reduction));
        }

        // 反击
        var attackerEntity = event.getSource().getEntity();
        if (!(attackerEntity instanceof net.minecraft.world.entity.LivingEntity attacker)) return;
        if (attacker == player) return;

        float attack = (float) player.getAttributeValue(
                net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE);
        float boost = 1.0f + 0.20f * level;

        double cx = attacker.getX(), cy = attacker.getY(), cz = attacker.getZ();

        hurtThroughArmor(attacker, attack * 0.40f * boost, player);

        java.util.List<net.minecraft.world.entity.LivingEntity> pool = new java.util.ArrayList<>();
        for (var other : serverLevel.getEntitiesOfClass(
                net.minecraft.world.entity.LivingEntity.class,
                new net.minecraft.world.phys.AABB(cx - 5, cy - 5, cz - 5, cx + 5, cy + 5, cz + 5))) {
            if (!other.isAlive()) continue;
            if (other == player) continue;
            if (other.distanceToSqr(cx, cy, cz) > 25.0) continue;
            if (other instanceof Player p && getAllies(player, 5.0).contains(p)) continue;
            if (other instanceof net.minecraft.world.entity.OwnableEntity ownable
                    && ownable.getOwner() != null) continue;
            pool.add(other);
        }

        if (pool.isEmpty()) {
            player.removeEffect(ModEffects.SOUL_BLAZE);
            return;
        }

        for (int i = 0; i < 4; i++) {
            var victim = pool.get(player.getRandom().nextInt(pool.size()));
            if (victim.isAlive()) {
                hurtThroughArmor(victim, attack * 0.30f * boost, player);
            }
        }
    }

    /** 卡厄斯兰那致命保护 + 最后一击 */
    private void onKhaslanaLethal(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Pre event) {
        if (!(event.getEntity() instanceof Player player)) return;
        if (player.level().isClientSide()) return;
        if (!player.hasEffect(ModEffects.KHASLANA)) return;
        if (event.getNewDamage() < player.getHealth()) return;

        event.setNewDamage(0.0f);

        player.removeEffect(ModEffects.KHASLANA);
        player.removeEffect(ModEffects.SOUL_BLAZE);
        player.heal(player.getMaxHealth() * 0.25f);

        pyricFinalStrike(player);
    }

    /** 最后一击：7 格内 960% 攻击力均分 */
    private static void pyricFinalStrike(Player player) {
        if (!(player.level() instanceof ServerLevel level)) return;

        float attack = (float) player.getAttributeValue(
                net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE);

        java.util.List<net.minecraft.world.entity.LivingEntity> victims = new java.util.ArrayList<>();
        for (var other : level.getEntitiesOfClass(
                net.minecraft.world.entity.LivingEntity.class,
                player.getBoundingBox().inflate(7.0))) {
            if (!other.isAlive() || other == player) continue;
            if (other.distanceToSqr(player) > 49.0) continue;
            if (other instanceof Player p && getAllies(player, 7.0).contains(p)) continue;
            if (other instanceof net.minecraft.world.entity.OwnableEntity ownable
                    && ownable.getOwner() != null) continue;
            victims.add(other);
        }

        if (!victims.isEmpty()) {
            float share = attack * 9.60f / victims.size();
            for (var victim : victims) {
                hurtThroughArmor(victim, share, player);
            }
        }

        khaslanaImplode(level, player, 1.0f, 0.2f, 0.2f);
        level.playSound(null, player.getX(), player.getY(), player.getZ(),
                net.minecraft.sounds.SoundEvents.WITHER_DEATH,
                net.minecraft.sounds.SoundSource.PLAYERS, 1.5f, 0.8f);
    }

    /** X + 右键：消耗全部毁伤，天降陨火 */
    public static void castPyricMeteors(Player player) {
        if (!(player.level() instanceof ServerLevel level)) return;
        if (countCharmItems(player, Moditems.Pyric_Corpus.get()) == 0) return;

        int wounds = getWounds(player);
        if (wounds <= 0) return;

        // 解除所有 debuff
        for (var inst : new java.util.ArrayList<>(player.getActiveEffects())) {
            if (inst.getEffect().value().getCategory()
                    == net.minecraft.world.effect.MobEffectCategory.HARMFUL) {
                player.removeEffect(inst.getEffect());
            }
        }

        bumpItemInt(player, Moditems.Pyric_Corpus.get(),
                ModDataComponents.KHASLANA_WOUNDS.get(), -wounds, 9999);

        float attack = (float) player.getAttributeValue(
                net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE);

        int spacing = 14;      // 每发间隔
        int fallTicks = 12;    // 从高空落到地面的时长

        // 解除变身的 5 秒计时从"最后一发落地"开始，陨石还在下落时不结算
        int lastImpactDelay = 10 + (wounds - 1) * spacing + fallTicks;
        player.getPersistentData().putLong("pyric_final_due", level.getGameTime() + lastImpactDelay + 100);

        for (int i = 0; i < wounds; i++) {
            final int index = i;
            final int startDelay = 10 + i * spacing;

            double angle = player.getRandom().nextDouble() * Math.PI * 2;
            double dist = 1.0 + player.getRandom().nextDouble() * 6.0;
            final double tx = player.getX() + Math.cos(angle) * dist;
            final double tz = player.getZ() + Math.sin(angle) * dist;
            final double ty = player.getY();

            // 高空下落轨迹（从 +20 格高处落下）
            for (int step = 0; step < fallTicks; step++) {
                final int s = step;
                later(level, startDelay + step, () -> {
                    if (!player.isAlive() || player.isDeadOrDying()) return;

                    double h = 20.0 - (20.0 * s / (double) fallTicks);

                    level.sendParticles(net.minecraft.core.particles.ParticleTypes.FLAME,
                            tx, ty + h, tz, 10, 0.4, 0.2, 0.4, 0.02);
                    level.sendParticles(net.minecraft.core.particles.ParticleTypes.LAVA,
                            tx, ty + h, tz, 3, 0.2, 0.1, 0.2, 0.0);
                    level.sendParticles(
                            new net.minecraft.core.particles.DustParticleOptions(
                                    new org.joml.Vector3f(1.0f, 0.5f, 0.1f), 1.6f),
                            tx, ty + h, tz, 8, 0.4, 0.2, 0.4, 0.03);
                });
            }

            // 落地爆炸
            later(level, startDelay + fallTicks, () -> {
                if (!player.isAlive()) return;

                level.sendParticles(net.minecraft.core.particles.ParticleTypes.EXPLOSION_EMITTER,
                        tx, ty + 0.5, tz, 2, 0.0, 0.0, 0.0, 0.0);
                level.sendParticles(
                        new net.minecraft.core.particles.DustParticleOptions(
                                new org.joml.Vector3f(1.0f, 0.4f, 0.1f), 2.0f),
                        tx, ty + 0.5, tz, 80, 3.0, 1.5, 3.0, 0.1);
                level.playSound(null, tx, ty, tz,
                        net.minecraft.sounds.SoundEvents.GENERIC_EXPLODE,
                        net.minecraft.sounds.SoundSource.PLAYERS, 1.5f, 0.9f);

                // 爆炸伤害
                java.util.List<net.minecraft.world.entity.LivingEntity> hit = new java.util.ArrayList<>();
                for (var other : level.getEntitiesOfClass(
                        net.minecraft.world.entity.LivingEntity.class,
                        new net.minecraft.world.phys.AABB(tx - 4, ty - 4, tz - 4, tx + 4, ty + 4, tz + 4))) {
                    if (!other.isAlive() || other == player) continue;
                    if (other.distanceToSqr(tx, ty, tz) > 16.0) continue;
                    if (other instanceof Player p && getAllies(player, 7.0).contains(p)) continue;
                    if (other instanceof net.minecraft.world.entity.OwnableEntity ownable
                            && ownable.getOwner() != null) continue;
                    hit.add(other);
                }

                for (var victim : hit) {
                    hurtThroughArmor(victim, attack * 11.70f, player);

                    if (hasLinkage(player, 8)) {
                        for (int h = 0; h < 5; h++) {
                            if (!victim.isAlive()) break;
                            hurtThroughArmor(victim, attack * 0.10f, player);
                        }
                    }

                    // 每发陨石追加（毁伤数量 × 4）次 45%
                    for (int k = 0; k < wounds * 4; k++) {
                        if (!victim.isAlive()) break;
                        hurtThroughArmor(victim, attack * 0.45f, player);
                    }
                }

                // 最后一发落地
                if (index == wounds - 1) {

                    // 消耗 >=4 点：额外 450% 由 7 格内均分（只结算一次）
                    if (wounds >= 4) {
                        java.util.List<net.minecraft.world.entity.LivingEntity> all = new java.util.ArrayList<>();
                        for (var other : level.getEntitiesOfClass(
                                net.minecraft.world.entity.LivingEntity.class,
                                player.getBoundingBox().inflate(7.0))) {
                            if (!other.isAlive() || other == player) continue;
                            if (other.distanceToSqr(player) > 49.0) continue;
                            if (other instanceof Player p && getAllies(player, 7.0).contains(p)) continue;
                            if (other instanceof net.minecraft.world.entity.OwnableEntity ownable
                                    && ownable.getOwner() != null) continue;
                            all.add(other);
                        }
                        if (!all.isEmpty()) {
                            float share = attack * 4.50f / all.size();
                            for (var victim : all) {
                                hurtThroughArmor(victim, share, player);
                            }
                        }
                    }

                    // 负世之诗：陨石落完后消耗 15% 生命获得 4 点毁伤（每次变身一次）
                    if (hasLinkage(player, 8) && !player.getPersistentData().getBoolean("hearts_ruin_bonus_done")) {
                        player.getPersistentData().putBoolean("hearts_ruin_bonus_done", true);
                        player.setHealth(Math.max(1.0f, player.getHealth() - player.getHealth() * 0.15f));
                        bumpItemInt(player, Moditems.Pyric_Corpus.get(),
                                ModDataComponents.KHASLANA_WOUNDS.get(), 4, 9999);
                    }

                    // 最后一击/变回：改由 onPyricTick 统一判断（毁伤为 0 持续 5 秒才触发）
                }
            });
        }
    }

    /** 变身攻击命中：目标身上冒红黑粒子 */
    private static void pyricHitParticles(ServerLevel level, net.minecraft.world.entity.LivingEntity target) {
        double x = target.getX();
        double y = target.getY() + target.getBbHeight() * 0.5;
        double z = target.getZ();

        level.sendParticles(
                new net.minecraft.core.particles.DustParticleOptions(
                        new org.joml.Vector3f(1.0f, 0.12f, 0.12f), 1.6f),
                x, y, z, 26, 0.5, 0.7, 0.5, 0.06);

        level.sendParticles(
                new net.minecraft.core.particles.DustParticleOptions(
                        new org.joml.Vector3f(0.05f, 0.05f, 0.05f), 1.6f),
                x, y, z, 20, 0.5, 0.7, 0.5, 0.06);
    }

    /** 变身结束判定：毁伤为 0 并持续 5 秒 → 最后一击 + 变回；期间获得毁伤则取消 */
    private void onPyricTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return;

        var data = player.getPersistentData();

        if (!player.hasEffect(ModEffects.KHASLANA)) {
            data.remove("pyric_final_due");
            return;
        }

        if (player.tickCount % 5 != 0) return;

        int wounds = getWounds(player);

        if (wounds > 0) {
            // 又有了毁伤 → 取消
            data.remove("pyric_final_due");
            return;
        }

        long now = player.level().getGameTime();

        if (!data.contains("pyric_final_due")) {
            data.putLong("pyric_final_due", now + 100);   // 5 秒后
            return;
        }

        if (now < data.getLong("pyric_final_due")) return;

        data.remove("pyric_final_due");
        player.removeEffect(ModEffects.KHASLANA);
        player.removeEffect(ModEffects.SOUL_BLAZE);
        pyricFinalStrike(player);
    }
    /** 被其他生物施加效果：+1 火种；队友给的则获得【白厄·爆伤强化】 */
    private void onPyricEffectReceived(net.neoforged.neoforge.event.entity.living.MobEffectEvent.Added event) {
        if (!(event.getEntity() instanceof Player player)) return;
        if (player.level().isClientSide()) return;
        if (countCharmItems(player, Moditems.Pyric_Corpus.get()) == 0) return;

        // 只认"别的生物施加"的效果
        // Guard: skip Phainon itself to avoid infinite recursion (StackOverflow).
        var addedEffect = event.getEffectInstance().getEffect().value();
        if (addedEffect == ModEffects.PHAINON_CRIT_DMG.value()) return;

        var source = event.getEffectSource();

        net.minecraft.world.entity.LivingEntity applier;

        if (source instanceof net.minecraft.world.entity.LivingEntity living) {
            if (living == player) return;
            applier = living;
        } else if (source == null && isChimeraEffect(event.getEffectInstance())) {
            applier = findNearbyAllyWithChimeraCurio(player);
            if (applier == null) return;
        } else {
            return;
        }

        // 变身期间不获得火种
        if (player.hasEffect(ModEffects.KHASLANA)) return;

        bumpItemInt(player, Moditems.Pyric_Corpus.get(),
                ModDataComponents.PYRIC_EMBERS.get(), 1, 15);

        if (applier instanceof Player ally && getAllies(player, 5.0).contains(ally)) {
            player.addEffect(new MobEffectInstance(ModEffects.PHAINON_CRIT_DMG, 300, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));
        }
    }

    /** 纷争之诗：免疫负面效果 */
    private void onHeartsStrifeImmune(net.neoforged.neoforge.event.entity.living.MobEffectEvent.Applicable event) {
        if (!(event.getEntity() instanceof Player player)) return;
        if (player.level().isClientSide()) return;
        if (event.getEffectInstance().getEffect().value().getCategory()
                != net.minecraft.world.effect.MobEffectCategory.HARMFUL) return;
        if (!hasLinkage(player, 3)) return;

        event.setResult(net.neoforged.neoforge.event.entity.living.MobEffectEvent.Applicable.Result.DO_NOT_APPLY);
    }

    /** 给目标挂上诡计减护甲（默认每秒续期） */
    private static void applyTrickeryArmor(net.minecraft.world.entity.LivingEntity victim,
                                           float pen, long durationTicks) {
        var armorAttr = victim.getAttribute(
                net.minecraft.world.entity.ai.attributes.Attributes.ARMOR);
        if (armorAttr == null) return;

        var armorId = net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(
                MOD_ID, "hearts_trickery_armor");

        armorAttr.addOrUpdateTransientModifier(new net.minecraft.world.entity.ai.attributes.AttributeModifier(
                armorId, -pen, net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL));

        TRICKERY_ARMOR.put(victim.getUUID(),
                victim.level().getGameTime() + durationTicks);
    }
    /** 诡计减护甲的目标（UUID → 到期时间） */
    private static final java.util.Map<java.util.UUID, Long> TRICKERY_ARMOR = new java.util.HashMap<>();

    /** 定期清理到期的诡计减护甲 */
    private void onTrickeryArmorTick(net.neoforged.neoforge.event.tick.ServerTickEvent.Post event) {
        var server = event.getServer();

        // 每秒让【老主顾】身上的减甲保持存在（不依赖命中）
        if (server.getTickCount() % 20 == 0) {
            for (var level : server.getAllLevels()) {
                for (Player wearer : level.players()) {
                    if (!hasLinkage(wearer, 7)) continue;

                    for (var marked : level.getEntitiesOfClass(
                            net.minecraft.world.entity.LivingEntity.class,
                            wearer.getBoundingBox().inflate(32.0))) {
                        if (marked == wearer || !marked.isAlive()) continue;
                        if (!marked.hasEffect(ModEffects.REGULAR_CUSTOMER)) continue;

                        applyTrickeryArmor(marked, 0.20f, 40L);

                        // 老主顾 5 格内的生物 -12%
                        for (var near : level.getEntitiesOfClass(
                                net.minecraft.world.entity.LivingEntity.class,
                                marked.getBoundingBox().inflate(5.0))) {
                            if (near == marked || near == wearer || !near.isAlive()) continue;
                            if (near.distanceToSqr(marked) > 25.0) continue;
                            applyTrickeryArmor(near, 0.12f, 40L);
                        }
                    }
                }
            }
        }

        // 清理到期的减甲
        if (TRICKERY_ARMOR.isEmpty()) return;

        var iterator = TRICKERY_ARMOR.entrySet().iterator();
        while (iterator.hasNext()) {
            var entry = iterator.next();

            for (var level : server.getAllLevels()) {
                var entity = level.getEntity(entry.getKey());
                if (entity == null) continue;
                if (level.getGameTime() < entry.getValue()) continue;

                if (entity instanceof net.minecraft.world.entity.LivingEntity living) {
                    var armorAttr = living.getAttribute(
                            net.minecraft.world.entity.ai.attributes.Attributes.ARMOR);
                    if (armorAttr != null) {
                        armorAttr.removeModifier(
                                net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(
                                        MOD_ID, "hearts_trickery_armor"));
                    }
                }
                iterator.remove();
                break;
            }
        }
    }
    // ===== Work Wonders with THEM =====

    private static int getWillpower(Player player) {
        return bumpItemInt(player, Moditems.Wonders_Them.get(),
                ModDataComponents.WILLPOWER.get(), 0, 10);
    }

    private static void addWillpower(Player player, int delta) {
        int v = bumpItemInt(player, Moditems.Wonders_Them.get(),
                ModDataComponents.WILLPOWER.get(), delta, 10);
        mirrorWillpower(player, v);
    }

    private static void mirrorWillpower(Player player, int value) {
        var curiosOpt = CuriosApi.getCuriosInventory(player);
        if (curiosOpt.isEmpty()) return;

        for (var handler : curiosOpt.get().getCurios().values()) {
            var stacks = handler.getStacks();
            for (int i = 0; i < stacks.getSlots(); i++) {
                var stack = stacks.getStackInSlot(i);
                if (!stack.is(Moditems.Wonders_Them.get())) continue;
                stack.set(ModDataComponents.WILLPOWER.get(), value);
            }
        }
    }

    /** 屏幕粒子辅助：单色尘 */
    private static void wondersDust(ServerLevel level, net.minecraft.world.entity.Entity e,
                                    float r, float g, float b, int count) {
        level.sendParticles(new net.minecraft.core.particles.DustParticleOptions(
                        new org.joml.Vector3f(r, g, b), 1.8f),
                e.getX(), e.getY() + 1.0, e.getZ(), count, 1.2, 1.2, 1.2, 0.08);
    }

    /** 五颜六色（淡青偏多） */
    private static void wondersRainbow(ServerLevel level, net.minecraft.world.entity.Entity e) {
        float[][] colors = {
                {0.55f, 0.95f, 1.0f}, {0.55f, 0.95f, 1.0f}, {0.55f, 0.95f, 1.0f},
                {1.0f, 0.4f, 0.4f}, {1.0f, 0.9f, 0.3f}, {0.5f, 1.0f, 0.5f},
                {0.8f, 0.5f, 1.0f}, {1.0f, 0.6f, 0.9f}
        };
        for (float[] c : colors) {
            wondersDust(level, e, c[0], c[1], c[2], 12);
        }
    }

    /** 5 格内非友方 */
    private static java.util.List<net.minecraft.world.entity.LivingEntity> wondersTargets(Player player,
                                                                                          ServerLevel level) {
        java.util.List<net.minecraft.world.entity.LivingEntity> result = new java.util.ArrayList<>();
        double cx = player.getX(), cy = player.getY(), cz = player.getZ();

        for (var other : level.getEntitiesOfClass(
                net.minecraft.world.entity.LivingEntity.class,
                new net.minecraft.world.phys.AABB(cx - 5, cy - 5, cz - 5, cx + 5, cy + 5, cz + 5))) {
            if (!other.isAlive() || other == player) continue;
            if (other.distanceToSqr(cx, cy, cz) > 25.0) continue;
            if (other instanceof Player p && getAllies(player, 5.0).contains(p)) continue;
            if (other instanceof net.minecraft.world.entity.OwnableEntity ownable
                    && ownable.getOwner() != null) continue;
            result.add(other);
        }
        return result;
    }

    /** 欢愉万相：攻击无视 30% 护甲 */
    private void onFacesArmorPen(net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent event) {
        if (event.getSource().is(net.minecraft.tags.DamageTypeTags.BYPASSES_ARMOR)) return;
        if (!(event.getSource().getEntity() instanceof Player attacker)) return;
        if (attacker == event.getEntity()) return;
        if (attacker.level().isClientSide()) return;
        if (!attacker.hasEffect(ModEffects.FACES_OF_ELATION)) return;

        var target = event.getEntity();
        float fullArmor = (float) target.getAttributeValue(
                net.minecraft.world.entity.ai.attributes.Attributes.ARMOR);
        if (fullArmor <= 0.0f) return;

        float toughness = (float) target.getAttributeValue(
                net.minecraft.world.entity.ai.attributes.Attributes.ARMOR_TOUGHNESS);

        float afterArmor = net.minecraft.world.damagesource.CombatRules.getDamageAfterAbsorb(
                target, event.getAmount(), event.getSource(), fullArmor * 0.7f, toughness);
        float needed = solveOriginalDamage(target, event.getSource(), afterArmor, fullArmor, toughness);
        event.setAmount(Math.max(needed, 0.0f));
    }
    /** C + 右键：指定【「欢愉」令使】并发动追加攻击 */
    public static void castEmanator(Player player, int entityId) {
        if (!(player.level() instanceof ServerLevel level)) return;
        if (countCharmItems(player, Moditems.Wonders_Them.get()) == 0) return;

        var entity = level.getEntity(entityId);
        if (!(entity instanceof net.minecraft.world.entity.LivingEntity target)) return;
        if (target == player) return;

        var data = player.getPersistentData();

        // 唯一：清理旧的
        if (data.hasUUID("wonders_emanator")) {
            var old = level.getEntity(data.getUUID("wonders_emanator"));
            if (old instanceof net.minecraft.world.entity.LivingEntity oldTarget) {
                oldTarget.removeEffect(ModEffects.EMANATOR_OF_ELATION);
            }
        }

        data.putUUID("wonders_emanator", target.getUUID());

        target.addEffect(new MobEffectInstance(ModEffects.EMANATOR_OF_ELATION,
                MobEffectInstance.INFINITE_DURATION, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()), player);
        target.addEffect(new MobEffectInstance(net.minecraft.world.effect.MobEffects.GLOWING,
                60, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()), player);

        wondersDust(level, target, 1.0f, 0.82f, 0.3f, 60);
        level.playSound(null, target.getX(), target.getY(), target.getZ(),
                net.minecraft.sounds.SoundEvents.FIREWORK_ROCKET_LAUNCH,
                net.minecraft.sounds.SoundSource.PLAYERS, 1.0f, 1.0f);

        // 追加攻击
        float attack = (float) player.getAttributeValue(
                net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE);

        for (var other : wondersTargets(player, level)) {
            hurtThroughArmor(other, attack * 0.50f, player);
            wondersDust(level, other, 0.05f, 0.05f, 0.05f, 15);      // 黑
            wondersDust(level, other, 0.55f, 0.95f, 1.0f, 15);       // 淡青
        }
    }

    /** X + 右键：愿力 ≥8 时发动【欢愉万相】 */
    public static void castFacesOfElation(Player player) {
        if (!(player.level() instanceof ServerLevel level)) return;
        if (countCharmItems(player, Moditems.Wonders_Them.get()) == 0) return;
        if (getWillpower(player) < 8) return;

        addWillpower(player, -8);   // 消耗 8 点【愿力】

        player.addEffect(new MobEffectInstance(ModEffects.FACES_OF_ELATION, 300, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));

        // 七色烟花冲天
        float[][] fireworks = {
                {1.0f, 0.2f, 0.2f}, {1.0f, 0.6f, 0.1f}, {1.0f, 0.95f, 0.2f},
                {0.3f, 1.0f, 0.3f}, {0.2f, 0.8f, 1.0f}, {0.4f, 0.4f, 1.0f},
                {0.8f, 0.3f, 1.0f}
        };
        for (int i = 0; i < fireworks.length; i++) {
            float[] col = fireworks[i];
            double angle = Math.PI * 2 * i / fireworks.length;

            for (int y = 0; y < 14; y++) {
                level.sendParticles(
                        new net.minecraft.core.particles.DustParticleOptions(
                                new org.joml.Vector3f(col[0], col[1], col[2]), 2.0f),
                        player.getX() + Math.cos(angle) * (0.6 + y * 0.05),
                        player.getY() + 0.3 + y * 0.35,
                        player.getZ() + Math.sin(angle) * (0.6 + y * 0.05),
                        2, 0.05, 0.05, 0.05, 0.02);
            }
        }
        level.playSound(null, player.getX(), player.getY(), player.getZ(),
                net.minecraft.sounds.SoundEvents.FIREWORK_ROCKET_LAUNCH,
                net.minecraft.sounds.SoundSource.PLAYERS, 1.0f, 1.0f);

        float attack = (float) player.getAttributeValue(
                net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE);

        var targets = wondersTargets(player, level);
        if (targets.isEmpty()) return;

        for (var target : targets) {
            hurtThroughArmor(target, attack * 2.00f, player);
            wondersRainbow(level, target);
        }

        for (int i = 0; i < 5; i++) {
            java.util.List<net.minecraft.world.entity.LivingEntity> alive = new java.util.ArrayList<>();
            for (var target : targets) {
                if (target.isAlive()) alive.add(target);
            }
            if (alive.isEmpty()) break;

            var picked = alive.get(player.getRandom().nextInt(alive.size()));
            hurtThroughArmor(picked, attack * 0.60f, player);
        }
    }

    /** 每秒：维护令使记录、愿力镜像、好活当赏 */
    private void onWondersTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return;
        if (player.tickCount % 20 != 0) return;

        if (countCharmItems(player, Moditems.Wonders_Them.get()) == 0) {
            // 脱下：清理令使
            var data = player.getPersistentData();
            if (data.hasUUID("wonders_emanator")) {
                if (player.level() instanceof ServerLevel level) {
                    var target = level.getEntity(data.getUUID("wonders_emanator"));
                    if (target instanceof net.minecraft.world.entity.LivingEntity living) {
                        living.removeEffect(ModEffects.EMANATOR_OF_ELATION);
                    }
                }
                data.remove("wonders_emanator");
            }
            return;
        }

        mirrorWillpower(player, getWillpower(player));

        // 光环标记同步：好活当赏期间，5 格内队友获得「与祂共演」暴伤标记
        boolean bangerNow = player.hasEffect(ModEffects.CERTIFIED_BANGER);
        for (var auraAlly : getAllies(player, 5.0)) {
            if (!(auraAlly instanceof net.minecraft.server.level.ServerPlayer auraSp)) continue;
            if (auraAlly.distanceToSqr(player) > 25.0) continue;

            int auraFlags = bangerNow
                    ? AuraFlags.WONDERS_CRIT_DAMAGE
                    : 0;

            net.neoforged.neoforge.network.PacketDistributor.sendToPlayer(auraSp,
                    new com.xiaoleikt.chimera.network.AuraFlagsPayload(auraSp.getId(), auraFlags));
        }

        // 令使：攻击力 +20%（属性修饰符维护）
        if (player.level() instanceof ServerLevel serverLevel) {
            var data = player.getPersistentData();
            if (data.hasUUID("wonders_emanator")) {
                var em = serverLevel.getEntity(data.getUUID("wonders_emanator"));
                if (em instanceof net.minecraft.world.entity.LivingEntity living
                        && living.hasEffect(ModEffects.EMANATOR_OF_ELATION)) {
                    var atkAttr = living.getAttribute(
                            net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE);
                    if (atkAttr != null) {
                        atkAttr.addOrUpdateTransientModifier(
                                new net.minecraft.world.entity.ai.attributes.AttributeModifier(
                                        net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(
                                                MOD_ID, "emanator_attack"),
                                        0.20,
                                        net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL));
                    }
                }
            }
        }

        // 欢愉万相：移速 +20%
        var speedAttr = player.getAttribute(
                net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED);
        if (speedAttr != null) {
            var speedId = net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(
                    MOD_ID, "faces_speed");
            if (player.hasEffect(ModEffects.FACES_OF_ELATION)) {
                speedAttr.addOrUpdateTransientModifier(
                        new net.minecraft.world.entity.ai.attributes.AttributeModifier(
                                speedId, 0.20,
                                net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL));
            } else {
                speedAttr.removeModifier(speedId);
            }
        }

        // 每 20 秒获得 10 秒【好活当赏】
        if (!player.hasEffect(ModEffects.CERTIFIED_BANGER)) {
            var data = player.getPersistentData();
            long now = player.level().getGameTime();
            long next = data.getLong("wonders_next");
            if (next <= 0L) {
                data.putLong("wonders_next", now + 400);
            } else if (now >= next) {
                player.addEffect(new MobEffectInstance(ModEffects.CERTIFIED_BANGER, 200, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));
                data.putLong("wonders_next", now + 400);
            }
        }
    }

    /** 攻击：+1 愿力 */
    private void onWondersAttack(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;
        if (!(event.getSource().getEntity() instanceof Player player)) return;
        if (player == event.getEntity()) return;
        if (player.level().isClientSide()) return;
        if (countCharmItems(player, Moditems.Wonders_Them.get()) == 0) return;

        addWillpower(player, 1);
    }

    /** 令使攻击：给佩戴者 +1 愿力 */
    private void onEmanatorAttack(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;
        if (!(event.getSource().getEntity() instanceof net.minecraft.world.entity.LivingEntity attacker)) return;
        if (attacker == event.getEntity()) return;
        if (attacker.level().isClientSide()) return;
        if (!attacker.hasEffect(ModEffects.EMANATOR_OF_ELATION)) return;

        for (Player owner : attacker.level().getEntitiesOfClass(
                Player.class, attacker.getBoundingBox().inflate(32.0))) {
            if (countCharmItems(owner, Moditems.Wonders_Them.get()) == 0) continue;
            addWillpower(owner, 1);
            return;
        }
    }

    /** 记录【好活当赏】期间佩戴者与队友造成的伤害 */
    private void onWondersRecordDamage(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;
        if (!(event.getSource().getEntity() instanceof net.minecraft.world.entity.LivingEntity attacker)) return;
        if (attacker == event.getEntity()) return;
        if (attacker.level().isClientSide()) return;

        Player owner = null;

        if (attacker instanceof Player p
                && countCharmItems(p, Moditems.Wonders_Them.get()) > 0) {
            owner = p;
        } else {
            for (Player candidate : attacker.level().getEntitiesOfClass(
                    Player.class, attacker.getBoundingBox().inflate(5.0))) {
                if (countCharmItems(candidate, Moditems.Wonders_Them.get()) == 0) continue;
                if (attacker.distanceToSqr(candidate) > 25.0) continue;
                if (!isAllyAttacker(candidate, attacker)) continue;
                owner = candidate;
                break;
            }
        }

        if (owner == null) return;
        if (!owner.hasEffect(ModEffects.CERTIFIED_BANGER)) return;

        float dealt = event.getNewDamage();
        if (dealt <= 0.0f) return;

        var data = owner.getPersistentData();
        double total = data.getDouble("wonders_record") + dealt;
        data.putDouble("wonders_record", total);

        var curiosOpt = CuriosApi.getCuriosInventory(owner);
        if (curiosOpt.isPresent()) {
            for (var handler : curiosOpt.get().getCurios().values()) {
                var stacks = handler.getStacks();
                for (int i = 0; i < stacks.getSlots(); i++) {
                    var stack = stacks.getStackInSlot(i);
                    if (!stack.is(Moditems.Wonders_Them.get())) continue;
                    stack.set(ModDataComponents.WONDERS_RECORD.get(), (int) total);
                }
            }
        }
    }

    /** 【好活当赏】结束：+1 愿力、60% 范围伤害、已记录伤害 20% 真实伤害 */
    private void onWondersBangerExpired(net.neoforged.neoforge.event.entity.living.MobEffectEvent.Expired event) {
        var inst = event.getEffectInstance();
        if (inst == null) return;
        if (inst.getEffect().value() != ModEffects.CERTIFIED_BANGER.value()) return;
        if (!(event.getEntity() instanceof Player player)) return;
        if (player.level().isClientSide()) return;
        if (!(player.level() instanceof ServerLevel level)) return;
        if (countCharmItems(player, Moditems.Wonders_Them.get()) == 0) return;

        addWillpower(player, 1);

        float attack = (float) player.getAttributeValue(
                net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE);

        var targets = wondersTargets(player, level);

        for (var target : targets) {
            hurtThroughArmor(target, attack * 0.60f, player);

            wondersDust(level, target, 1.0f, 0.1f, 0.1f, 30);
            level.sendParticles(net.minecraft.core.particles.ParticleTypes.FLAME,
                    target.getX(), target.getY() + 1.0, target.getZ(), 20, 1.0, 1.0, 1.0, 0.05);
            level.sendParticles(net.minecraft.core.particles.ParticleTypes.EXPLOSION_EMITTER,
                    target.getX(), target.getY() + 1.0, target.getZ(), 1, 0.0, 0.0, 0.0, 0.0);
        }

        var data = player.getPersistentData();
        double recorded = data.getDouble("wonders_record");
        data.putDouble("wonders_record", 0.0);

        var curiosOpt2 = CuriosApi.getCuriosInventory(player);
        if (curiosOpt2.isPresent()) {
            for (var handler : curiosOpt2.get().getCurios().values()) {
                var stacks = handler.getStacks();
                for (int i = 0; i < stacks.getSlots(); i++) {
                    var stack = stacks.getStackInSlot(i);
                    if (!stack.is(Moditems.Wonders_Them.get())) continue;
                    stack.set(ModDataComponents.WONDERS_RECORD.get(), 0);
                }
            }
        }

        if (recorded <= 0.0) return;

        float trueDamage = (float) (recorded * 0.20);
        for (var target : targets) {
            if (!target.isAlive()) continue;
            dealTrueDamage(target, trueDamage, player);
        }
    }
    // ===== Grow Grace from Grit =====

    private static int getRepellency(Player player) {
        return bumpItemInt(player, Moditems.Grow_Grace_From_Grit.get(),
                ModDataComponents.REPELLENCY.get(), 0, 1000);
    }

    private static void addRepellency(Player player, int delta) {
        int v = bumpItemInt(player, Moditems.Grow_Grace_From_Grit.get(),
                ModDataComponents.REPELLENCY.get(), delta, 1000);
        mirrorRepellency(player, v);
    }

    private static void mirrorRepellency(Player player, int value) {
        var curiosOpt = CuriosApi.getCuriosInventory(player);
        if (curiosOpt.isEmpty()) return;

        for (var handler : curiosOpt.get().getCurios().values()) {
            var stacks = handler.getStacks();
            for (int i = 0; i < stacks.getSlots(); i++) {
                var stack = stacks.getStackInSlot(i);
                if (!stack.is(Moditems.Grow_Grace_From_Grit.get())) continue;
                stack.set(ModDataComponents.REPELLENCY.get(), value);
            }
        }
    }

    /** 佩戴者与 5 格内队友（含最低血量者额外一次） */
    private static void gritHealGroup(Player player, float armorBased, float flat) {
        float amount = armorBased + flat;

        player.heal(amount);

        net.minecraft.world.entity.LivingEntity lowest = null;
        double lowestRatio = 1.1;

        for (var ally : getAllies(player, 5.0)) {
            if (ally == player) continue;
            if (ally.distanceToSqr(player) > 25.0) continue;
            if (!(ally instanceof Player)) continue;

            ally.heal(amount);

            double ratio = ally.getHealth() / Math.max(1.0f, ally.getMaxHealth());
            if (ratio < lowestRatio) {
                lowestRatio = ratio;
                lowest = ally;
            }
        }

        if (lowest != null && lowest != player) {
            lowest.heal(amount);
        }
    }

    /** 攻击：+300 抵御值、治疗；已指定【美学底本】后强化攻击 */
    private void onGritAttack(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        if (!(event.getSource().getEntity() instanceof Player player)) return;

        if (player == event.getEntity()) return;
        if (player.level().isClientSide()) return;
        if (!(player.level() instanceof ServerLevel level)) return;
        if (!(event.getEntity() instanceof net.minecraft.world.entity.LivingEntity target)) return;
        if (countCharmItems(player, Moditems.Grow_Grace_From_Grit.get()) == 0) return;

        float armor = (float) player.getAttributeValue(
                net.minecraft.world.entity.ai.attributes.Attributes.ARMOR);

        addRepellency(player, 300);
        gritHealGroup(player, armor * 0.12f, 24.0f);

        var data = player.getPersistentData();
        if (!data.hasUUID("grit_foundation")) return;

        // 强化攻击：100% 护甲值伤害（+15% 若持有【好活当赏】）
        float dmg = armor * 1.00f;
        if (player.hasEffect(ModEffects.CERTIFIED_BANGER)) {
            dmg += armor * 0.15f;
        }

        double cx = target.getX(), cy = target.getY(), cz = target.getZ();

        hurtThroughArmor(target, dmg, player);
        gritParticles(level, target);

        for (var other : level.getEntitiesOfClass(
                net.minecraft.world.entity.LivingEntity.class,
                new net.minecraft.world.phys.AABB(cx - 5, cy - 5, cz - 5, cx + 5, cy + 5, cz + 5))) {
            if (!other.isAlive() || other == target || other == player) continue;
            if (other.distanceToSqr(cx, cy, cz) > 25.0) continue;
            if (other instanceof Player p && getAllies(player, 5.0).contains(p)) continue;
            if (other instanceof net.minecraft.world.entity.OwnableEntity ownable
                    && ownable.getOwner() != null) continue;

            hurtThroughArmor(other, dmg, player);
            gritParticles(level, other);
        }

        gritHealGroup(player, armor * 0.08f, 16.0f);
    }

    /** 淡蓝 + 淡黄粒子 */
    private static void gritParticles(ServerLevel level, net.minecraft.world.entity.Entity entity) {
        level.sendParticles(new net.minecraft.core.particles.DustParticleOptions(
                        new org.joml.Vector3f(0.55f, 0.85f, 1.0f), 1.7f),
                entity.getX(), entity.getY() + 1.0, entity.getZ(), 25, 1.0, 1.0, 1.0, 0.06);
        level.sendParticles(new net.minecraft.core.particles.DustParticleOptions(
                        new org.joml.Vector3f(1.0f, 0.95f, 0.55f), 1.7f),
                entity.getX(), entity.getY() + 1.0, entity.getZ(), 25, 1.0, 1.0, 1.0, 0.06);
    }

    /** 受伤：只受 40%，其余 60% 由【抵御值】抵扣 */
    private void onGritDamageTransfer(net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent event) {
        var victim = event.getEntity();
        if (victim.level().isClientSide()) return;

        // 找到为受击者提供庇护的佩戴者（自己或 5 格内佩戴者，含宠物）
        Player owner = null;

        if (victim instanceof Player self
                && countCharmItems(self, Moditems.Grow_Grace_From_Grit.get()) > 0) {
            owner = self;
        } else {
            for (Player candidate : victim.level().getEntitiesOfClass(
                    Player.class, victim.getBoundingBox().inflate(5.0))) {
                if (countCharmItems(candidate, Moditems.Grow_Grace_From_Grit.get()) == 0) continue;
                if (victim.distanceToSqr(candidate) > 25.0) continue;
                if (!isAllyAttacker(candidate, victim)) continue;

                owner = candidate;
                break;
            }
        }

        if (owner == null) return;

        float amount = event.getAmount();
        if (amount <= 0.0f) return;

        // 佩戴者持有【好活当赏】且受击者血量 ≤50%：受到伤害降低 30%
        if (owner.hasEffect(ModEffects.CERTIFIED_BANGER)
                && victim.getHealth() / Math.max(1.0f, victim.getMaxHealth()) <= 0.5f) {
            amount *= 0.70f;
        }

        // 只承受 40%，剩余 60% 由佩戴者的【抵御值】等额抵扣
        float transferred = amount * 0.60f;
        event.setAmount(amount * 0.40f);

        int pool = getRepellency(owner);
        if (pool <= 0) return;

        int absorbed = (int) Math.min(transferred, pool);
        addRepellency(owner, -absorbed);
    }

    /** C + 右键：指定【美学底本】 */
    public static void castFoundation(Player player, int entityId) {
        if (!(player.level() instanceof ServerLevel level)) return;
        if (countCharmItems(player, Moditems.Grow_Grace_From_Grit.get()) == 0) return;

        var entity = level.getEntity(entityId);
        if (!(entity instanceof net.minecraft.world.entity.LivingEntity target)) return;
        if (target == player) return;

        var data = player.getPersistentData();

        // 唯一：清理旧的
        if (data.hasUUID("grit_foundation")) {
            var old = level.getEntity(data.getUUID("grit_foundation"));
            if (old instanceof net.minecraft.world.entity.LivingEntity oldTarget) {
                oldTarget.removeEffect(ModEffects.FOUNDATION_AESTHETICS);
                var oldSpeed = oldTarget.getAttribute(
                        net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED);
                if (oldSpeed != null) {
                    oldSpeed.removeModifier(net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(
                            MOD_ID, "grit_foundation_speed"));
                }
            }
        }

        data.putUUID("grit_foundation", target.getUUID());
        target.addEffect(new MobEffectInstance(ModEffects.FOUNDATION_AESTHETICS,
                MobEffectInstance.INFINITE_DURATION, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()), player);

        // 黄色 + 蓝色粒子
        level.sendParticles(new net.minecraft.core.particles.DustParticleOptions(
                        new org.joml.Vector3f(1.0f, 0.85f, 0.3f), 1.8f),
                target.getX(), target.getY() + 1.0, target.getZ(), 40, 0.8, 1.0, 0.8, 0.05);
        level.sendParticles(new net.minecraft.core.particles.DustParticleOptions(
                        new org.joml.Vector3f(0.4f, 0.7f, 1.0f), 1.8f),
                target.getX(), target.getY() + 1.0, target.getZ(), 40, 0.8, 1.0, 0.8, 0.05);

        level.playSound(null, target.getX(), target.getY(), target.getZ(),
                net.minecraft.sounds.SoundEvents.AMBIENT_UNDERWATER_ENTER,
                net.minecraft.sounds.SoundSource.PLAYERS, 1.0f, 1.0f);

        addRepellency(player, 400);
    }

    /** 每秒：维护【好活当赏】、底本移速、脱下清理 */
    private void onGritTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return;
        if (player.tickCount % 20 != 0) return;

        var data = player.getPersistentData();

        if (countCharmItems(player, Moditems.Grow_Grace_From_Grit.get()) == 0) {
            if (data.hasUUID("grit_foundation")) {
                if (player.level() instanceof ServerLevel level) {
                    var target = level.getEntity(data.getUUID("grit_foundation"));
                    if (target instanceof net.minecraft.world.entity.LivingEntity living) {
                        living.removeEffect(ModEffects.FOUNDATION_AESTHETICS);
                        var speed = living.getAttribute(
                                net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED);
                        if (speed != null) {
                            speed.removeModifier(net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(
                                    MOD_ID, "grit_foundation_speed"));
                        }
                    }
                }
                data.remove("grit_foundation");
            }
            return;
        }

        mirrorRepellency(player, getRepellency(player));

        // 底本移速 +30%
        if (data.hasUUID("grit_foundation") && player.level() instanceof ServerLevel level) {
            var target = level.getEntity(data.getUUID("grit_foundation"));
            if (target instanceof net.minecraft.world.entity.LivingEntity living) {
                var speed = living.getAttribute(
                        net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED);
                if (speed != null) {
                    speed.addOrUpdateTransientModifier(
                            new net.minecraft.world.entity.ai.attributes.AttributeModifier(
                                    net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(
                                            MOD_ID, "grit_foundation_speed"),
                                    0.30,
                                    net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL));
                }
            }
        }

        // 每 20 秒获得 10 秒【好活当赏】
        if (!player.hasEffect(ModEffects.CERTIFIED_BANGER)) {
            long now = player.level().getGameTime();
            long next = data.getLong("grit_next");
            if (next <= 0L) {
                data.putLong("grit_next", now + 400);
            } else if (now >= next) {
                player.addEffect(new MobEffectInstance(ModEffects.CERTIFIED_BANGER, 200, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));
                data.putLong("grit_next", now + 400);
            }
        }
    }

    /** 持有【好活当赏】：佩戴者与队友攻击额外 40% 攻击力伤害 */
    /** 找到为 entity 提供【好活当赏】加成的佩戴者（自己或 5 格内佩戴者且持有好活当赏） */
    /** 找到为 entity 提供【好活当赏】加成的佩戴者（自己或 5 格内佩戴者，含宠物） */
    private static Player gritBangerOwner(net.minecraft.world.entity.LivingEntity entity) {
        if (entity instanceof Player self) {
            if (countCharmItems(self, Moditems.Grow_Grace_From_Grit.get()) > 0
                    && self.hasEffect(ModEffects.CERTIFIED_BANGER)) {
                return self;
            }
        }

        for (Player owner : entity.level().getEntitiesOfClass(
                Player.class, entity.getBoundingBox().inflate(5.0))) {
            if (countCharmItems(owner, Moditems.Grow_Grace_From_Grit.get()) == 0) continue;
            if (!owner.hasEffect(ModEffects.CERTIFIED_BANGER)) continue;
            if (entity.distanceToSqr(owner) > 25.0) continue;
            if (!isAllyAttacker(owner, entity)) continue;
            return owner;
        }
        return null;
    }

    private void onGritBangerExtra(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;
        if (!(event.getSource().getEntity() instanceof net.minecraft.world.entity.LivingEntity attacker)) return;
        if (attacker == event.getEntity()) return;
        if (attacker.level().isClientSide()) return;
        if (!(event.getEntity() instanceof net.minecraft.world.entity.LivingEntity target)) return;

        // 判定：攻击者自己佩戴且持有【好活当赏】，或 5 格内有这样的佩戴者（含宠物）
        Player owner = gritBangerOwner(attacker);
        if (owner == null) return;

        float atk = (float) attacker.getAttributeValue(
                net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE);
        hurtThroughArmor(target, atk * 0.40f, owner);
    }
    // ===== Ante Up, the Abyss Answers =====

    private static final int ANTE_MAX_FERVOR = 30;

    private static int getFervor(Player player) {
        return bumpItemInt(player, Moditems.Ante_Up_The_Abyss.get(),
                ModDataComponents.FERVOR.get(), 0, ANTE_MAX_FERVOR);
    }

    private static void addFervor(Player player, int delta) {
        int v = bumpItemInt(player, Moditems.Ante_Up_The_Abyss.get(),
                ModDataComponents.FERVOR.get(), delta, ANTE_MAX_FERVOR);
        mirrorAnte(player, v);
    }

    private static void mirrorAnte(Player player, int value) {
        var curiosOpt = CuriosApi.getCuriosInventory(player);
        if (curiosOpt.isEmpty()) return;

        for (var handler : curiosOpt.get().getCurios().values()) {
            var stacks = handler.getStacks();
            for (int i = 0; i < stacks.getSlots(); i++) {
                var stack = stacks.getStackInSlot(i);
                if (!stack.is(Moditems.Ante_Up_The_Abyss.get())) continue;
                stack.set(ModDataComponents.FERVOR.get(), value);
            }
        }
    }


    /** 金黄色粒子 */
    private static void anteParticles(ServerLevel level, net.minecraft.world.entity.Entity entity, int amount) {
        level.sendParticles(new net.minecraft.core.particles.DustParticleOptions(
                        new org.joml.Vector3f(1.0f, 0.82f, 0.25f), 2.0f),
                entity.getX(), entity.getY() + 1.0, entity.getZ(),
                amount, 1.2, 1.2, 1.2, 0.08);
    }

    private static java.util.List<net.minecraft.world.entity.LivingEntity> anteTargets(Player player,
                                                                                        ServerLevel level) {
        java.util.List<net.minecraft.world.entity.LivingEntity> result = new java.util.ArrayList<>();
        double cx = player.getX(), cy = player.getY(), cz = player.getZ();

        for (var other : level.getEntitiesOfClass(
                net.minecraft.world.entity.LivingEntity.class,
                new net.minecraft.world.phys.AABB(cx - 5, cy - 5, cz - 5, cx + 5, cy + 5, cz + 5))) {
            if (!other.isAlive() || other == player) continue;
            if (other.distanceToSqr(cx, cy, cz) > 25.0) continue;
            if (other instanceof Player p && getAllies(player, 5.0).contains(p)) continue;
            if (other instanceof net.minecraft.world.entity.OwnableEntity ownable
                    && ownable.getOwner() != null) continue;
            result.add(other);
        }
        return result;
    }

    /** 每秒维护【好活当赏】与移速 */
    private void onAnteTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return;
        if (player.tickCount % 20 != 0) return;

        var speedAttr = player.getAttribute(
                net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED);
        var speedId = net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(
                MOD_ID, "ante_banger_speed");

        if (countCharmItems(player, Moditems.Ante_Up_The_Abyss.get()) == 0) {
            if (speedAttr != null) speedAttr.removeModifier(speedId);
            return;
        }

        int fervor = getFervor(player);
        mirrorAnte(player, fervor);

        // 每 20 秒获得 15 秒【好活当赏】
        if (!player.hasEffect(ModEffects.CERTIFIED_BANGER)) {
            var data = player.getPersistentData();
            long now = player.level().getGameTime();
            long next = data.getLong("ante_next");

            if (next <= 0L) {
                data.putLong("ante_next", now + 400);
            } else if (now >= next) {
                player.addEffect(new MobEffectInstance(ModEffects.CERTIFIED_BANGER, 300, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));
                data.putLong("ante_next", now + 400);
            }
        }

        // 持有【好活当赏】：移速 +30%
        if (speedAttr != null) {
            if (player.hasEffect(ModEffects.CERTIFIED_BANGER)) {
                speedAttr.addOrUpdateTransientModifier(
                        new net.minecraft.world.entity.ai.attributes.AttributeModifier(
                                speedId, 0.30,
                                net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL));
            } else {
                speedAttr.removeModifier(speedId);
            }
        }
    }

    /** 攻击：640% 目标及 5 格范围 + 12 点【热意】 */
    private void onAnteAttack(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        if (!(event.getSource().getEntity() instanceof Player player)) return;
        if (player == event.getEntity()) return;
        if (player.level().isClientSide()) return;
        if (!(player.level() instanceof ServerLevel level)) return;
        if (!(event.getEntity() instanceof net.minecraft.world.entity.LivingEntity target)) return;
        if (countCharmItems(player, Moditems.Ante_Up_The_Abyss.get()) == 0) return;

        float attack = (float) player.getAttributeValue(
                net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE);
        float damage = attack * 6.40f;

        double cx = target.getX(), cy = target.getY(), cz = target.getZ();

        hurtThroughArmor(target, damage, player);
        anteParticles(level, target, 30);

        level.playSound(null, target.getX(), target.getY(), target.getZ(),
                net.minecraft.sounds.SoundEvents.PLAYER_SPLASH,
                net.minecraft.sounds.SoundSource.PLAYERS, 1.0f, 1.0f);

        for (var other : level.getEntitiesOfClass(
                net.minecraft.world.entity.LivingEntity.class,
                new net.minecraft.world.phys.AABB(cx - 5, cy - 5, cz - 5, cx + 5, cy + 5, cz + 5))) {
            if (!other.isAlive() || other == target || other == player) continue;
            if (other.distanceToSqr(cx, cy, cz) > 25.0) continue;
            if (other instanceof Player p && getAllies(player, 5.0).contains(p)) continue;
            if (other instanceof net.minecraft.world.entity.OwnableEntity ownable
                    && ownable.getOwner() != null) continue;

            hurtThroughArmor(other, damage, player);
            anteParticles(level, other, 12);
        }

        addFervor(player, 12);
    }

    /** C + 右键：消耗【热意】爆发（两种模式） */
    public static void castAnteSplash(Player player) {
        if (!(player.level() instanceof ServerLevel level)) return;
        if (countCharmItems(player, Moditems.Ante_Up_The_Abyss.get()) == 0) return;

        int fervor = getFervor(player);
        if (fervor < 10) return;

        boolean banger = player.hasEffect(ModEffects.CERTIFIED_BANGER);

        // 持有【好活当赏】时消耗全部；否则消耗 10 点
        int spend = banger ? fervor : 10;
        addFervor(player, -spend);

        float attack = (float) player.getAttributeValue(
                net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE);

        var targets = anteTargets(player, level);
        if (targets.isEmpty()) return;

        for (var target : targets) {
            hurtThroughArmor(target, attack * 0.60f, player);
            anteParticles(level, target, banger ? 60 : 30);
        }

        level.playSound(null, player.getX(), player.getY(), player.getZ(),
                net.minecraft.sounds.SoundEvents.SPLASH_POTION_BREAK,
                net.minecraft.sounds.SoundSource.PLAYERS, 1.2f, 1.0f);

        for (int i = 0; i < 10; i++) {
            java.util.List<net.minecraft.world.entity.LivingEntity> alive = new java.util.ArrayList<>();
            for (var target : targets) {
                if (target.isAlive()) alive.add(target);
            }
            if (alive.isEmpty()) break;

            var picked = alive.get(player.getRandom().nextInt(alive.size()));
            hurtThroughArmor(picked, attack * 0.18f, player);
        }

        // 每消耗 1 点【热意】追加一次 21%
        if (!banger) return;

        for (int i = 0; i < spend; i++) {
            java.util.List<net.minecraft.world.entity.LivingEntity> alive = new java.util.ArrayList<>();
            for (var target : targets) {
                if (target.isAlive()) alive.add(target);
            }
            if (alive.isEmpty()) break;

            var picked = alive.get(player.getRandom().nextInt(alive.size()));
            hurtThroughArmor(picked, attack * 0.21f, player);
        }
    }

    /** 【好活当赏】结束：清空【热意】并爆发 */
    private void onAnteBangerExpired(net.neoforged.neoforge.event.entity.living.MobEffectEvent.Expired event) {
        var inst = event.getEffectInstance();
        if (inst == null) return;
        if (inst.getEffect().value() != ModEffects.CERTIFIED_BANGER.value()) return;
        if (!(event.getEntity() instanceof Player player)) return;
        if (player.level().isClientSide()) return;
        if (!(player.level() instanceof ServerLevel level)) return;
        if (countCharmItems(player, Moditems.Ante_Up_The_Abyss.get()) == 0) return;

        int fervor = getFervor(player);
        if (fervor <= 0) return;

        addFervor(player, -fervor);

        float attack = (float) player.getAttributeValue(
                net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE);

        var targets = anteTargets(player, level);
        if (targets.isEmpty()) return;

        for (var target : targets) {
            hurtThroughArmor(target, attack * 0.60f, player);
            anteParticles(level, target, 60);
        }

        level.playSound(null, player.getX(), player.getY(), player.getZ(),
                net.minecraft.sounds.SoundEvents.SPLASH_POTION_BREAK,
                net.minecraft.sounds.SoundSource.PLAYERS, 1.2f, 1.0f);

        for (int i = 0; i < 10; i++) {
            java.util.List<net.minecraft.world.entity.LivingEntity> alive = new java.util.ArrayList<>();
            for (var target : targets) {
                if (target.isAlive()) alive.add(target);
            }
            if (alive.isEmpty()) break;

            var picked = alive.get(player.getRandom().nextInt(alive.size()));
            hurtThroughArmor(picked, attack * 0.18f, player);
        }

        for (int i = 0; i < fervor; i++) {
            java.util.List<net.minecraft.world.entity.LivingEntity> alive = new java.util.ArrayList<>();
            for (var target : targets) {
                if (target.isAlive()) alive.add(target);
            }
            if (alive.isEmpty()) break;

            var picked = alive.get(player.getRandom().nextInt(alive.size()));
            hurtThroughArmor(picked, attack * 0.21f, player);
        }
    }
    // ===== Wings Heed No Borders =====

    private static int getAtmosphere(Player player) {
        return bumpItemInt(player, Moditems.Wings_Heed_No_Borders.get(),
                ModDataComponents.ATMOSPHERE.get(), 0, 50);
    }

    private static void addAtmosphere(Player player, int delta) {
        int v = bumpItemInt(player, Moditems.Wings_Heed_No_Borders.get(),
                ModDataComponents.ATMOSPHERE.get(), delta, 50);
        mirrorWings(player, v, getSongsterCount(player), getSongsterHp(player), getSongsterMax(player));
    }

    private static int getSongsterCount(Player player) {
        return bumpItemInt(player, Moditems.Wings_Heed_No_Borders.get(),
                ModDataComponents.SONGSTER_COUNT.get(), 0, 3);
    }

    private static int getSongsterHp(Player player) {
        return bumpItemInt(player, Moditems.Wings_Heed_No_Borders.get(),
                ModDataComponents.SONGSTER_HP.get(), 0, 99999);
    }

    private static int getSongsterMax(Player player) {
        return bumpItemInt(player, Moditems.Wings_Heed_No_Borders.get(),
                ModDataComponents.SONGSTER_MAX.get(), 0, 99999);
    }

    private static void setSongster(Player player, int count, int hp, int max) {
        bumpItemInt(player, Moditems.Wings_Heed_No_Borders.get(),
                ModDataComponents.SONGSTER_COUNT.get(), count - getSongsterCount(player), 3);
        bumpItemInt(player, Moditems.Wings_Heed_No_Borders.get(),
                ModDataComponents.SONGSTER_HP.get(), hp - getSongsterHp(player), 99999);
        bumpItemInt(player, Moditems.Wings_Heed_No_Borders.get(),
                ModDataComponents.SONGSTER_MAX.get(), max - getSongsterMax(player), 99999);
        mirrorWings(player, getAtmosphere(player), count, hp, max);
    }

    private static void mirrorWings(Player player, int atmosphere, int count, int hp, int max) {
        var curiosOpt = CuriosApi.getCuriosInventory(player);
        if (curiosOpt.isEmpty()) return;

        for (var handler : curiosOpt.get().getCurios().values()) {
            var stacks = handler.getStacks();
            for (int i = 0; i < stacks.getSlots(); i++) {
                var stack = stacks.getStackInSlot(i);
                if (!stack.is(Moditems.Wings_Heed_No_Borders.get())) continue;
                stack.set(ModDataComponents.ATMOSPHERE.get(), atmosphere);
                stack.set(ModDataComponents.SONGSTER_COUNT.get(), count);
                stack.set(ModDataComponents.SONGSTER_HP.get(), hp);
                stack.set(ModDataComponents.SONGSTER_MAX.get(), max);
            }
        }
    }

    /** 三色粒子（淡紫 / 淡蓝 / 金黄） */
    private static void wingsParticles(ServerLevel level, net.minecraft.world.entity.Entity entity) {
        level.sendParticles(new net.minecraft.core.particles.DustParticleOptions(
                        new org.joml.Vector3f(0.85f, 0.65f, 1.0f), 1.8f),
                entity.getX(), entity.getY() + 1.0, entity.getZ(), 25, 0.8, 1.0, 0.8, 0.05);
        level.sendParticles(new net.minecraft.core.particles.DustParticleOptions(
                        new org.joml.Vector3f(0.55f, 0.85f, 1.0f), 1.8f),
                entity.getX(), entity.getY() + 1.0, entity.getZ(), 25, 0.8, 1.0, 0.8, 0.05);
        level.sendParticles(new net.minecraft.core.particles.DustParticleOptions(
                        new org.joml.Vector3f(1.0f, 0.85f, 0.35f), 1.8f),
                entity.getX(), entity.getY() + 1.0, entity.getZ(), 25, 0.8, 1.0, 0.8, 0.05);
    }

    /** 舞台火花：左右两侧向天空喷射 */
    private static void wingsStageJets(ServerLevel level, Player player) {
        var blue = new net.minecraft.core.particles.DustParticleOptions(
                new org.joml.Vector3f(0.4f, 0.75f, 1.0f), 2.0f);
        var gold = new net.minecraft.core.particles.DustParticleOptions(
                new org.joml.Vector3f(1.0f, 0.85f, 0.3f), 2.0f);
        var purple = new net.minecraft.core.particles.DustParticleOptions(
                new org.joml.Vector3f(0.85f, 0.65f, 1.0f), 2.0f);

        double x = player.getX();
        double y = player.getY();
        double z = player.getZ();

        var right = player.getLookAngle();
        var sideX = -right.z;
        var sideZ = right.x;

        for (int side = -1; side <= 1; side += 2) {
            for (int i = 0; i < 40; i++) {
                double out = 1.2 + i * 0.09;
                double up = i * 0.22;
                level.sendParticles(blue,
                        x + sideX * out * side, y + up, z + sideZ * out * side,
                        1, 0.05, 0.05, 0.05, 0.02);
                level.sendParticles(gold,
                        x + sideX * out * side * 0.8, y + up * 0.9, z + sideZ * out * side * 0.8,
                        1, 0.05, 0.05, 0.05, 0.02);
                level.sendParticles(purple,
                        x + sideX * out * side * 0.6, y + up * 1.1, z + sideZ * out * side * 0.6,
                        1, 0.05, 0.05, 0.05, 0.02);
            }
        }
    }

    /** 每秒：维持【Fever】与忆灵状态 */
    private void onWingsTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return;
        if (player.tickCount % 20 != 0) return;
        if (countCharmItems(player, Moditems.Wings_Heed_No_Borders.get()) == 0) {
            // 脱下饰品：清理已指定的【特邀嘉宾】
            var guestData = player.getPersistentData();
            if (guestData.hasUUID("wings_guest")) {
                if (player.level() instanceof ServerLevel serverLevel) {
                    var guestEntity = serverLevel.getEntity(guestData.getUUID("wings_guest"));
                    if (guestEntity instanceof net.minecraft.world.entity.LivingEntity living) {
                        living.removeEffect(ModEffects.SPECIAL_GUEST);

                        var guestSpeed = living.getAttribute(
                                net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED);
                        if (guestSpeed != null) {
                            guestSpeed.removeModifier(
                                    net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(
                                            MOD_ID, "special_guest_speed"));
                        }
                    }
                }
                guestData.remove("wings_guest");
            }

            // 脱下饰品：移除【Fever】
            player.removeEffect(ModEffects.FEVER);
            return;
        }

        int count = getSongsterCount(player);
        int hp = getSongsterHp(player);
        int max = getSongsterMax(player);

        mirrorWings(player, getAtmosphere(player), count, hp, max);

        if (count < 3) return;

        if (hp <= 0) {
            // 忆灵倒下：全部重置
            setSongster(player, 0, 0, 0);
            player.removeEffect(ModEffects.FEVER);

            int atmo = getAtmosphere(player);
            if (atmo > 0) addAtmosphere(player, -atmo);
            return;
        }

        if (!player.hasEffect(ModEffects.FEVER)) {
            player.addEffect(new MobEffectInstance(ModEffects.FEVER,
                    MobEffectInstance.INFINITE_DURATION, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));
        }
    }

    /** 攻击/吃/喝：佩戴者或 5 格内队友都会 +1 气氛 */
    private void onWingsAtmosphereGain(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        if (!(event.getSource().getEntity() instanceof net.minecraft.world.entity.LivingEntity attacker)) return;
        if (attacker == event.getEntity()) return;
        if (attacker.level().isClientSide()) return;

        if (attacker instanceof Player selfWearer
                && countCharmItems(selfWearer, Moditems.Wings_Heed_No_Borders.get()) > 0) {
            addAtmosphere(selfWearer, 1);
        }

        for (Player owner : attacker.level().getEntitiesOfClass(
                Player.class, attacker.getBoundingBox().inflate(5.0))) {
            if (countCharmItems(owner, Moditems.Wings_Heed_No_Borders.get()) == 0) continue;
            if (attacker.distanceToSqr(owner) > 25.0) continue;
            if (!isAllyAttacker(owner, attacker)) continue;
            if (owner == attacker) continue;

            addAtmosphere(owner, 1);
        }
    }

    /** 特邀嘉宾攻击：佩戴者 +2 气氛 */
    private void onGuestAttack(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        if (!(event.getSource().getEntity() instanceof net.minecraft.world.entity.LivingEntity guest)) return;
        if (guest == event.getEntity()) return;
        if (guest.level().isClientSide()) return;
        if (!guest.hasEffect(ModEffects.SPECIAL_GUEST)) return;

        for (Player owner : guest.level().getEntitiesOfClass(
                Player.class, guest.getBoundingBox().inflate(32.0))) {
            if (countCharmItems(owner, Moditems.Wings_Heed_No_Borders.get()) == 0) continue;
            addAtmosphere(owner, 2);
            return;
        }
    }

    /** 吃食物 / 喝药水：佩戴者或 5 格内队友都会给佩戴者 +1 气氛 */
    private void onWingsUseItem(net.neoforged.neoforge.event.entity.living.LivingEntityUseItemEvent.Finish event) {
        if (!(event.getEntity() instanceof Player player)) return;
        if (player.level().isClientSide()) return;

        var stack = event.getItem();
        boolean food = stack.has(net.minecraft.core.component.DataComponents.FOOD);
        boolean potion = stack.getItem() instanceof net.minecraft.world.item.PotionItem
                || stack.getItem() instanceof net.minecraft.world.item.ThrowablePotionItem;

        if (!food && !potion) return;

        if (countCharmItems(player, Moditems.Wings_Heed_No_Borders.get()) > 0) {
            addAtmosphere(player, 1);
        }

        for (Player owner : player.level().getEntitiesOfClass(
                Player.class, player.getBoundingBox().inflate(5.0))) {
            if (owner == player) continue;
            if (countCharmItems(owner, Moditems.Wings_Heed_No_Borders.get()) == 0) continue;
            if (player.distanceToSqr(owner) > 25.0) continue;
            if (!isAllyAttacker(owner, player)) continue;

            addAtmosphere(owner, 1);
        }
    }

    /** 攻击：召唤乐手、治疗忆灵、范围伤害 */
    private void onWingsAttack(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        if (!(event.getSource().getEntity() instanceof Player player)) return;
        if (player == event.getEntity()) return;
        if (player.level().isClientSide()) return;
        if (!(player.level() instanceof ServerLevel level)) return;
        if (!(event.getEntity() instanceof net.minecraft.world.entity.LivingEntity target)) return;
        if (countCharmItems(player, Moditems.Wings_Heed_No_Borders.get()) == 0) return;

        int atmosphere = getAtmosphere(player);
        int count = getSongsterCount(player);
        int hp = getSongsterHp(player);
        int max = getSongsterMax(player);

        // 召唤
        int want = 1;
        if (atmosphere >= 12) want = 3;
        else if (atmosphere >= 6) want = 2;

        while (count < want) {
            count++;
            restoreFood(player, 20);
        }

        if (count >= 3 && max <= 0) {
            max = (int) (player.getMaxHealth() * 0.70f);
            hp = max;
            player.addEffect(new MobEffectInstance(ModEffects.FEVER,
                    MobEffectInstance.INFINITE_DURATION, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));
            wingsStageJets(level, player);
        }

        // 治疗忆灵 + 6 气氛
        if (max > 0 && hp > 0) {
            hp = max;
        }
        addAtmosphere(player, 6);

        setSongster(player, count, hp, max);

        if (max <= 0 || hp <= 0) return;

        // 150% 忆灵生命上限伤害
        float damage = max * 1.50f;
        double cx = target.getX(), cy = target.getY(), cz = target.getZ();

        hurtThroughArmor(target, damage, player);
        wingsParticles(level, target);

        for (var other : level.getEntitiesOfClass(
                net.minecraft.world.entity.LivingEntity.class,
                new net.minecraft.world.phys.AABB(cx - 5, cy - 5, cz - 5, cx + 5, cy + 5, cz + 5))) {
            if (!other.isAlive() || other == target || other == player) continue;
            if (other.distanceToSqr(cx, cy, cz) > 25.0) continue;
            if (other instanceof Player p && getAllies(player, 5.0).contains(p)) continue;
            if (other instanceof net.minecraft.world.entity.OwnableEntity ownable
                    && ownable.getOwner() != null) continue;

            hurtThroughArmor(other, damage, player);
            wingsParticles(level, other);
        }
    }

    /** 受击：50% 概率由忆灵承担 */
    private void onWingsTransferDamage(net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent event) {
        if (!(event.getEntity() instanceof Player player)) return;
        if (player.level().isClientSide()) return;
        if (countCharmItems(player, Moditems.Wings_Heed_No_Borders.get()) == 0) return;
        if (getSongsterCount(player) < 3) return;

        int hp = getSongsterHp(player);
        if (hp <= 0) return;
        if (player.getRandom().nextInt(2) != 0) return;

        float amount = event.getAmount();
        int absorb = (int) Math.min(amount, hp);

        event.setAmount(Math.max(0.0f, amount - absorb));

        int newHp = hp - absorb;
        setSongster(player, 3, newHp, getSongsterMax(player));

        if (newHp <= 0) {
            // 忆灵倒下
            setSongster(player, 0, 0, 0);
            player.removeEffect(ModEffects.FEVER);
            int atmo = getAtmosphere(player);
            if (atmo > 0) addAtmosphere(player, -atmo);
        }
    }

    /** Fever：佩戴者与队友无视护甲 + 佩戴者增伤 */
    private void onFeverArmorPen(net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent event) {
        if (event.getSource().is(net.minecraft.tags.DamageTypeTags.BYPASSES_ARMOR)) return;   // 真实伤害不需要穿透补偿
        if (!(event.getSource().getEntity() instanceof net.minecraft.world.entity.LivingEntity attacker)) return;
        if (attacker == event.getEntity()) return;
        if (attacker.level().isClientSide()) return;
        if (!attacker.hasEffect(ModEffects.FEVER)) return;

        var target = event.getEntity();
        float fullArmor = (float) target.getAttributeValue(
                net.minecraft.world.entity.ai.attributes.Attributes.ARMOR);
        if (fullArmor <= 0.0f) return;

        int atmosphere = attacker instanceof Player p ? getAtmosphere(p) : 0;
        float pen = 0.15f + atmosphere * 0.005f;

        float toughness = (float) target.getAttributeValue(
                net.minecraft.world.entity.ai.attributes.Attributes.ARMOR_TOUGHNESS);

        float afterArmor = net.minecraft.world.damagesource.CombatRules.getDamageAfterAbsorb(
                target, event.getAmount(), event.getSource(), fullArmor * (1.0f - pen), toughness);
        float needed = solveOriginalDamage(target, event.getSource(), afterArmor, fullArmor, toughness);
        event.setAmount(Math.max(needed, 0.0f));
    }

    /** Fever：佩戴者 5 格内的生物受到的伤害 +16% */
    private void onFeverNearbyVulnerable(net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent event) {
        var victim = event.getEntity();
        if (victim.level().isClientSide()) return;

        for (Player owner : victim.level().getEntitiesOfClass(
                Player.class, victim.getBoundingBox().inflate(5.0))) {
            if (countCharmItems(owner, Moditems.Wings_Heed_No_Borders.get()) == 0) continue;
            if (!owner.hasEffect(ModEffects.FEVER)) continue;
            if (victim == owner) continue;
            if (victim.distanceToSqr(owner) > 25.0) continue;
            if (victim instanceof Player p && getAllies(owner, 5.0).contains(p)) continue;

            event.setAmount(event.getAmount() * 1.16f);
            return;
        }
    }
    /** C + 右键：指定【特邀嘉宾】 */
    public static void castSpecialGuest(Player player, int entityId) {
        if (!(player.level() instanceof ServerLevel level)) return;
        if (countCharmItems(player, Moditems.Wings_Heed_No_Borders.get()) == 0) return;

        var entity = level.getEntity(entityId);
        if (!(entity instanceof net.minecraft.world.entity.LivingEntity target)) return;
        if (target == player) return;

        // 只能存在一位：先清理旧的【特邀嘉宾】
        var guestData = player.getPersistentData();
        if (guestData.hasUUID("wings_guest")) {
            var oldEntity = level.getEntity(guestData.getUUID("wings_guest"));
            if (oldEntity instanceof net.minecraft.world.entity.LivingEntity oldGuest) {
                oldGuest.removeEffect(ModEffects.SPECIAL_GUEST);

                var oldSpeed = oldGuest.getAttribute(
                        net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED);
                if (oldSpeed != null) {
                    oldSpeed.removeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(
                                    MOD_ID, "special_guest_speed"));
                }
            }
            guestData.remove("wings_guest");
        }

        target.addEffect(new MobEffectInstance(ModEffects.SPECIAL_GUEST,
                MobEffectInstance.INFINITE_DURATION, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()), player);
        player.getPersistentData().putUUID("wings_guest", target.getUUID());

        var speedAttr = target.getAttribute(
                net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED);
        if (speedAttr != null) {
            speedAttr.addOrUpdateTransientModifier(
                    new net.minecraft.world.entity.ai.attributes.AttributeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(
                                    MOD_ID, "special_guest_speed"),
                            1.00,
                            net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL));
        }

        if (target instanceof Player guest) {
            var food = guest.getFoodData();
            food.setFoodLevel(Math.min(20, food.getFoodLevel() + 4));
            food.setSaturation(20.0f);
        }

                // 三色粒子
        level.sendParticles(new net.minecraft.core.particles.DustParticleOptions(
                        new org.joml.Vector3f(0.55f, 0.85f, 1.0f), 1.8f),
                target.getX(), target.getY() + 1.0, target.getZ(), 40, 0.8, 1.0, 0.8, 0.05);
        level.sendParticles(new net.minecraft.core.particles.DustParticleOptions(
                        new org.joml.Vector3f(1.0f, 0.85f, 0.3f), 1.8f),
                target.getX(), target.getY() + 1.0, target.getZ(), 40, 0.8, 1.0, 0.8, 0.05);
        level.sendParticles(new net.minecraft.core.particles.DustParticleOptions(
                        new org.joml.Vector3f(0.85f, 0.65f, 1.0f), 1.8f),
                target.getX(), target.getY() + 1.0, target.getZ(), 40, 0.8, 1.0, 0.8, 0.05);
        // 经验球拾取音效
        level.playSound(null, target.getX(), target.getY(), target.getZ(),
                net.minecraft.sounds.SoundEvents.EXPERIENCE_ORB_PICKUP,
                net.minecraft.sounds.SoundSource.PLAYERS, 1.0f, 1.0f);
    }

    // ===== Of Fire and Far Faring =====

    /** 黄色粒子：向外扩散的冲击波（\\\ 佩戴者 ///） */
    private static void faringShockwave(ServerLevel level, net.minecraft.world.entity.Entity center, double radius) {
        var dust = new net.minecraft.core.particles.DustParticleOptions(
                new org.joml.Vector3f(1.0f, 0.85f, 0.25f), 1.8f);

        double cx = center.getX();
        double cy = center.getY();
        double cz = center.getZ();

        for (int ring = 0; ring < 3; ring++) {
            double r = radius * (0.45 + ring * 0.28);
            int points = (int) (r * 24);

            for (int i = 0; i < points; i++) {
                double a = Math.PI * 2 * i / points;
                double px = cx + Math.cos(a) * r;
                double pz = cz + Math.sin(a) * r;

                level.sendParticles(dust, px, cy + 0.15, pz, 1, 0.05, 0.05, 0.05, 0.02);
                level.sendParticles(net.minecraft.core.particles.ParticleTypes.END_ROD,
                        px, cy + 0.25, pz, 1, 0.02, 0.02, 0.02, 0.0);
            }
        }

        // 两侧斜向的 \\\ 和 /// 火花
        for (int side = -1; side <= 1; side += 2) {
            for (int i = 0; i < 18; i++) {
                double d = 0.4 + i * 0.28;
                level.sendParticles(dust,
                        cx + side * d, cy + 0.3 + i * 0.12, cz,
                        1, 0.05, 0.05, 0.05, 0.0);
            }
        }
    }

    /** 每秒：佩戴者与 5 格内队友获得【拓星视界】，佩戴者回 4 饥饿 */
    private void onFaringTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return;
        if (player.tickCount % 20 != 0) return;
        if (countCharmItems(player, Moditems.Of_Fire_And_Far_Faring.get()) == 0) return;

        var own = player.getEffect(ModEffects.STARBLAZER_VISIOSCAPE);
        if (own == null || own.getDuration() <= 60) {
            player.addEffect(new MobEffectInstance(ModEffects.STARBLAZER_VISIOSCAPE, 300, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));
        }

        for (var ally : getAllies(player, 5.0)) {
            if (ally == player) continue;
            if (ally.distanceToSqr(player) > 25.0) continue;
            if (!(ally instanceof Player)) continue;

            var eff = ally.getEffect(ModEffects.STARBLAZER_VISIOSCAPE);
            if (eff == null || eff.getDuration() <= 60) {
                ally.addEffect(new MobEffectInstance(ModEffects.STARBLAZER_VISIOSCAPE, 300, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()), player);
            }
        }

        }

    /** 拓星视界：攻击无视 20% 护甲 */
    private void onStarblazerArmorPen(net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent event) {
        if (event.getSource().is(net.minecraft.tags.DamageTypeTags.BYPASSES_ARMOR)) return;   // 真实伤害不需要穿透补偿
        if (!(event.getSource().getEntity() instanceof net.minecraft.world.entity.LivingEntity attacker)) return;
        if (attacker == event.getEntity()) return;
        if (attacker.level().isClientSide()) return;
        if (!attacker.hasEffect(ModEffects.STARBLAZER_VISIOSCAPE)) return;

        var target = event.getEntity();
        float fullArmor = (float) target.getAttributeValue(
                net.minecraft.world.entity.ai.attributes.Attributes.ARMOR);
        if (fullArmor <= 0.0f) return;

        float toughness = (float) target.getAttributeValue(
                net.minecraft.world.entity.ai.attributes.Attributes.ARMOR_TOUGHNESS);

        float afterArmor = net.minecraft.world.damagesource.CombatRules.getDamageAfterAbsorb(
                target, event.getAmount(), event.getSource(), fullArmor * 0.8f, toughness);
        float needed = solveOriginalDamage(target, event.getSource(), afterArmor, fullArmor, toughness);
        event.setAmount(Math.max(needed, 0.0f));
    }

    /** 攻击：给佩戴者与队友【领航旗语】；360% 范围 + 7 次随机 56% */
    private void onFaringAttack(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        if (!(event.getSource().getEntity() instanceof Player player)) return;
        if (player == event.getEntity()) return;
        if (player.level().isClientSide()) return;
        if (!(player.level() instanceof ServerLevel level)) return;
        if (!(event.getEntity() instanceof net.minecraft.world.entity.LivingEntity target)) return;
        // 先处理饥饿：佩戴者或 5 格内队友攻击，都会让附近的佩戴者恢复 4 点
        boolean wearer = countCharmItems(player, Moditems.Of_Fire_And_Far_Faring.get()) > 0;

        if (wearer) {
            restoreFood(player, 4);
        }

        for (Player owner : player.level().getEntitiesOfClass(
                Player.class, player.getBoundingBox().inflate(5.0))) {
            if (countCharmItems(owner, Moditems.Of_Fire_And_Far_Faring.get()) == 0) continue;
            if (player.distanceToSqr(owner) > 25.0) continue;
            if (!isAllyAttacker(owner, player)) continue;

            restoreFood(owner, 4);
        }

        // 其余效果只在佩戴者本人攻击时触发
        if (!wearer) return;

        // 领航旗语
        player.addEffect(new MobEffectInstance(ModEffects.NAVIGATORS_SEMAPHORE, 300, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));

        for (var ally : getAllies(player, 5.0)) {
            if (ally == player || ally.distanceToSqr(player) > 25.0) continue;
            if (!(ally instanceof Player)) continue;

            ally.addEffect(new MobEffectInstance(ModEffects.NAVIGATORS_SEMAPHORE, 300, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()), player);
        }

        float attack = (float) player.getAttributeValue(
                net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE);

        double cx = target.getX(), cy = target.getY(), cz = target.getZ();
        java.util.List<net.minecraft.world.entity.LivingEntity> targets = new java.util.ArrayList<>();

        for (var other : level.getEntitiesOfClass(
                net.minecraft.world.entity.LivingEntity.class,
                new net.minecraft.world.phys.AABB(cx - 5, cy - 5, cz - 5, cx + 5, cy + 5, cz + 5))) {
            if (!other.isAlive() || other == target || other == player) continue;
            if (other.distanceToSqr(cx, cy, cz) > 25.0) continue;
            if (other instanceof Player p && getAllies(player, 5.0).contains(p)) continue;
            if (other instanceof net.minecraft.world.entity.OwnableEntity ownable
                    && ownable.getOwner() != null) continue;

            targets.add(other);
        }

        hurtThroughArmor(target, attack * 3.60f, player);
        faringShockwave(level, target, 5.0);

        for (var other : targets) {
            hurtThroughArmor(other, attack * 3.60f, player);
            faringShockwave(level, other, 4.0);
        }

        java.util.List<net.minecraft.world.entity.LivingEntity> all = new java.util.ArrayList<>(targets);
        all.add(target);

        for (int i = 0; i < 7; i++) {
            java.util.List<net.minecraft.world.entity.LivingEntity> alive = new java.util.ArrayList<>();
            for (var other : all) {
                if (other.isAlive()) alive.add(other);
            }
            if (alive.isEmpty()) break;

            var picked = alive.get(player.getRandom().nextInt(alive.size()));
            hurtThroughArmor(picked, attack * 0.56f, player);
        }
    }

    /** 持有【拓星视界】时：攻击随机获得【同行协议：裁决 / 歼破】 */
    private void onFaringProtocol(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        if (!(event.getSource().getEntity() instanceof net.minecraft.world.entity.LivingEntity attacker)) return;
        if (attacker == event.getEntity()) return;
        if (attacker.level().isClientSide()) return;
        if (!attacker.hasEffect(ModEffects.STARBLAZER_VISIOSCAPE)) return;

        int roll = attacker.getRandom().nextInt(2);
        var effect = roll == 0 ? ModEffects.PROTOCOL_VERDICT : ModEffects.PROTOCOL_DECIMATION;

        attacker.addEffect(new MobEffectInstance(effect, 200, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));
    }
    // ===== All Karma Comes Due =====

    /** 煞火缠身：真实降低护甲（UUID → 到期时间） */
    private static final java.util.Map<java.util.UUID, Long> BALEFIRE_ARMOR = new java.util.HashMap<>();

    private static int getKarmaCharges(Player player) {
        return bumpItemInt(player, Moditems.Karma_Due.get(),
                ModDataComponents.KARMA_CHARGES.get(), 0, 9);
    }

    private static void addKarmaCharges(Player player, int delta) {
        int value = bumpItemInt(player, Moditems.Karma_Due.get(),
                ModDataComponents.KARMA_CHARGES.get(), delta, 9);
        mirrorKarma(player, value);
    }

    private static void mirrorKarma(Player player, int value) {
        var curiosOpt = CuriosApi.getCuriosInventory(player);
        if (curiosOpt.isEmpty()) return;

        for (var handler : curiosOpt.get().getCurios().values()) {
            var stacks = handler.getStacks();
            for (int i = 0; i < stacks.getSlots(); i++) {
                var stack = stacks.getStackInSlot(i);
                if (!stack.is(Moditems.Karma_Due.get())) continue;
                stack.set(ModDataComponents.KARMA_CHARGES.get(), value);
            }
        }
    }

    /** 火焰 + 红色粒子 */
    private static void karmaParticles(ServerLevel level, net.minecraft.world.entity.Entity entity) {
        level.sendParticles(net.minecraft.core.particles.ParticleTypes.FLAME,
                entity.getX(), entity.getY() + 1.0, entity.getZ(), 40, 1.0, 1.0, 1.0, 0.05);
        level.sendParticles(net.minecraft.core.particles.ParticleTypes.LAVA,
                entity.getX(), entity.getY() + 0.5, entity.getZ(), 8, 0.5, 0.5, 0.5, 0.0);
        level.sendParticles(
                new net.minecraft.core.particles.DustParticleOptions(
                        new org.joml.Vector3f(1.0f, 0.1f, 0.1f), 1.6f),
                entity.getX(), entity.getY() + 1.0, entity.getZ(), 40, 1.0, 1.0, 1.0, 0.05);
    }

    private static java.util.List<net.minecraft.world.entity.LivingEntity> karmaTargets(
            Player player, ServerLevel level, double radius) {
        java.util.List<net.minecraft.world.entity.LivingEntity> result = new java.util.ArrayList<>();
        double cx = player.getX(), cy = player.getY(), cz = player.getZ();
        double sq = radius * radius;

        for (var other : level.getEntitiesOfClass(
                net.minecraft.world.entity.LivingEntity.class,
                new net.minecraft.world.phys.AABB(cx - radius, cy - radius, cz - radius,
                        cx + radius, cy + radius, cz + radius))) {
            if (!other.isAlive() || other == player) continue;
            if (other.distanceToSqr(cx, cy, cz) > sq) continue;
            if (other instanceof Player p && getAllies(player, radius).contains(p)) continue;
            if (other instanceof net.minecraft.world.entity.OwnableEntity ownable
                    && ownable.getOwner() != null) continue;
            result.add(other);
        }
        return result;
    }

    /** 每秒：周围生物获得【煞火缠身】，并维护真实减甲 */
    private void onKarmaTick(net.neoforged.neoforge.event.tick.ServerTickEvent.Post event) {
        var server = event.getServer();
        if (server.getTickCount() % 20 != 0) return;   // 每秒执行一次，避免每 tick 扫描
        long now = server.overworld().getGameTime();

        // 清理过期减甲
        var iterator = BALEFIRE_ARMOR.entrySet().iterator();
        while (iterator.hasNext()) {
            var entry = iterator.next();
            if (now < entry.getValue()) continue;

            for (var level : server.getAllLevels()) {
                var entity = level.getEntity(entry.getKey());
                if (!(entity instanceof net.minecraft.world.entity.LivingEntity living)) continue;

                if (living.hasEffect(ModEffects.BALEFIRE_BIND)) continue;

                var armorAttr = living.getAttribute(
                        net.minecraft.world.entity.ai.attributes.Attributes.ARMOR);
                if (armorAttr != null) {
                    armorAttr.removeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(
                                    MOD_ID, "karma_balefire_armor"));
                }
                iterator.remove();
                break;
            }
        }

        for (Player player : server.getPlayerList().getPlayers()) {
            if (countCharmItems(player, Moditems.Karma_Due.get()) == 0) continue;
            if (!(player.level() instanceof ServerLevel level)) continue;

            for (var target : karmaTargets(player, level, 5.0)) {
                target.addEffect(new MobEffectInstance(ModEffects.BALEFIRE_BIND, 200, 0, false, true), player);

                var armorAttr = target.getAttribute(
                        net.minecraft.world.entity.ai.attributes.Attributes.ARMOR);
                if (armorAttr == null) continue;

                armorAttr.addOrUpdateTransientModifier(
                        new net.minecraft.world.entity.ai.attributes.AttributeModifier(
                                net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(
                                        MOD_ID, "karma_balefire_armor"),
                                -0.30,
                                net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL));
                BALEFIRE_ARMOR.put(target.getUUID(), now + 220);
            }
        }
    }

    /** 煞火缠身：受到的伤害提高 50% */
    private void onBalefireDamageTaken(net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent event) {
        var victim = event.getEntity();
        if (victim.level().isClientSide()) return;
        if (!victim.hasEffect(ModEffects.BALEFIRE_BIND)) return;

        event.setAmount(event.getAmount() * 1.50f);
    }

    /** 攻击：+1 充能；满 9 点触发爆发并进入【无量忿怒】 */
    private void onKarmaAttack(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        if (!(event.getSource().getEntity() instanceof Player player)) return;
        if (player == event.getEntity()) return;
        if (player.level().isClientSide()) return;
        if (!(player.level() instanceof ServerLevel level)) return;
        if (!(event.getEntity() instanceof net.minecraft.world.entity.LivingEntity target)) return;
        if (countCharmItems(player, Moditems.Karma_Due.get()) == 0) return;

        float maxHealth = player.getMaxHealth();
        boolean fury = player.hasEffect(ModEffects.INFINITE_FURY);

        // 无量忿怒：100% 生命上限伤害 + 嘲讽
        if (fury) {
            hurtThroughArmor(target, maxHealth * 1.00f, player);
            target.addEffect(new MobEffectInstance(ModEffects.TAUNT, 100, 0, false, true), player);

            // 消耗 10% 生命上限：72% 范围 + 4 次 24% 随机
            float cost = maxHealth * 0.10f;
            if (player.getHealth() - cost < 1.0f) {
                player.setHealth(1.0f);
            } else {
                player.setHealth(player.getHealth() - cost);
            }

            var targets = karmaTargets(player, level, 5.0);
            for (var other : targets) {
                hurtThroughArmor(other, maxHealth * 0.72f, player);
                karmaParticles(level, other);
            }

            for (int i = 0; i < 4; i++) {
                java.util.List<net.minecraft.world.entity.LivingEntity> alive = new java.util.ArrayList<>();
                for (var other : targets) {
                    if (other.isAlive()) alive.add(other);
                }
                if (alive.isEmpty()) break;

                var picked = alive.get(player.getRandom().nextInt(alive.size()));
                hurtThroughArmor(picked, maxHealth * 0.24f, player);
            }
        }

        // 充能
        addKarmaCharges(player, 1);

        if (getKarmaCharges(player) < 9) return;

        addKarmaCharges(player, -9);

        // 爆发：回饥饿（溢出转治疗）+ 72% 生命值范围伤害
        restoreFoodOverflow(player, 25);

        float maxHp = player.getMaxHealth();
        for (var other : karmaTargets(player, level, 5.0)) {
            hurtThroughArmor(other, maxHp * 0.72f, player);
            karmaParticles(level, other);
        }

        player.addEffect(new MobEffectInstance(ModEffects.INFINITE_FURY, 200, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));
    }

    /** 无量忿怒：致命伤害免死 + 50% 治疗 + 开天剑气 */
    private void onKarmaFatal(net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent event) {
        if (!(event.getEntity() instanceof Player player)) return;
        if (player.level().isClientSide()) return;
        if (!player.hasEffect(ModEffects.INFINITE_FURY)) return;
        if (player.getHealth() - event.getAmount() > 0.0f) return;
        if (!(player.level() instanceof ServerLevel level)) return;

        event.setCanceled(true);
        event.setAmount(0.0f);

        player.setHealth(Math.max(1.0f, player.getMaxHealth() * 0.50f));
        player.removeEffect(ModEffects.INFINITE_FURY);

        karmaSlashBeam(player, level);
    }

    /** 竖劈剑气：向准心方向斩出高耸剑气 */
    private static void karmaSlashBeam(Player player, ServerLevel level) {
        var look = player.getLookAngle();
        var horizontal = new net.minecraft.world.phys.Vec3(look.x, 0.0, look.z).normalize();

        double startX = player.getX();
        double startY = player.getY();
        double startZ = player.getZ();

        float maxHealth = player.getMaxHealth();
        float damage = maxHealth * 3.50f;

        // 粒子：前端厚重、后段稀疏的剑气（像一道飞出去的刃 + 尾流）
        var random = level.getRandom();
        var redDust = new net.minecraft.core.particles.DustParticleOptions(
                new org.joml.Vector3f(1.0f, 0.08f, 0.08f), 2.4f);
        var orangeDust = new net.minecraft.core.particles.DustParticleOptions(
                new org.joml.Vector3f(1.0f, 0.45f, 0.10f), 2.0f);

        for (int step = 1; step <= 18; step++) {
            double t = step / 18.0;
            // 前端（t→1）最厚，靠近玩家的后段快速变稀
            double density = 0.10 + 0.90 * Math.pow(t, 2.2);

            double px = startX + horizontal.x * step;
            double pz = startZ + horizontal.z * step;

            for (double lat = -2.8; lat <= 2.8; lat += 0.7) {
                double ox = -horizontal.z * lat;
                double oz = horizontal.x * lat;

                for (int y = -6; y <= 14; y++) {
                    if (random.nextDouble() > density) continue;

                    level.sendParticles(net.minecraft.core.particles.ParticleTypes.FLAME,
                            px + ox, startY + y, pz + oz, 1, 0.10, 0.10, 0.10, 0.015);

                    if ((y & 1) == 0) {
                        level.sendParticles(redDust,
                                px + ox, startY + y, pz + oz, 1, 0.06, 0.06, 0.06, 0.0);
                    }
                    if (y % 5 == 0 && t > 0.5) {
                        level.sendParticles(orangeDust,
                                px + ox, startY + y, pz + oz, 1, 0.10, 0.10, 0.10, 0.0);
                    }
                }
            }

            // 刃脊：用火焰/橙尘，不再用蓝色灵魂火
            for (int y = -4; y <= 12; y++) {
                if (random.nextDouble() > density) continue;
                level.sendParticles(net.minecraft.core.particles.ParticleTypes.FLAME,
                        px, startY + y, pz, 2, 0.06, 0.06, 0.06, 0.01);
            }

            // 尾流：后段拖出稀疏火焰
            if (t < 0.55) {
                for (int w = 0; w < 3; w++) {
                    level.sendParticles(net.minecraft.core.particles.ParticleTypes.FLAME,
                            px - horizontal.x * (w * 0.8), startY + 1 + random.nextDouble() * 6,
                            pz - horizontal.z * (w * 0.8), 1, 0.3, 0.3, 0.3, 0.0);
                }
            }
        }

        // 落点冲击波（前端最重的地方）
        double endX = startX + horizontal.x * 18;
        double endZ = startZ + horizontal.z * 18;
        for (int i = 0; i < 140; i++) {
            double a = Math.PI * 2 * i / 140.0;
            level.sendParticles(net.minecraft.core.particles.ParticleTypes.FLAME,
                    endX + Math.cos(a) * 3.2, startY + 0.3, endZ + Math.sin(a) * 3.2,
                    1, 0.15, 0.15, 0.15, 0.02);
            level.sendParticles(redDust,
                    endX + Math.cos(a) * 3.2, startY + random.nextDouble() * 8,
                    endZ + Math.sin(a) * 3.2, 1, 0.15, 0.15, 0.15, 0.02);
        }
        // 伤害判定：前方 16 格、横向 ±2.5 格、纵向 ±8 格
        for (var other : level.getEntitiesOfClass(
                net.minecraft.world.entity.LivingEntity.class,
                player.getBoundingBox().inflate(16.0))) {
            if (!other.isAlive() || other == player) continue;
            if (other instanceof Player p && getAllies(player, 16.0).contains(p)) continue;
            if (other instanceof net.minecraft.world.entity.OwnableEntity ownable
                    && ownable.getOwner() != null) continue;

            var delta = new net.minecraft.world.phys.Vec3(
                    other.getX() - startX, 0.0, other.getZ() - startZ);
            double forward = delta.dot(horizontal);
            if (forward <= 0.0 || forward > 16.0) continue;

            double lateral = Math.abs(delta.x * horizontal.z - delta.z * horizontal.x);
            if (lateral > 2.5) continue;

            double dy = other.getY() - startY;
            if (dy < -4.0 || dy > 8.0) continue;

            hurtThroughArmor(other, damage, player);
            karmaParticles(level, other);
        }
    }

    /** 嘲讽：让目标持续盯着施加者 */
    private void onTauntTick(net.neoforged.neoforge.event.tick.ServerTickEvent.Post event) {
        var server = event.getServer();
        if (server.getTickCount() % 10 != 0) return;   // 每秒执行一次，避免每 tick 扫描

        for (var level : server.getAllLevels()) {
            for (var entity : level.getEntities().getAll()) {
                if (!(entity instanceof net.minecraft.world.entity.Mob mob)) continue;
                if (!mob.hasEffect(ModEffects.TAUNT)) continue;

                var data = mob.getPersistentData();
                if (!data.hasUUID("taunt_owner")) continue;

                Player owner = level.getPlayerByUUID(data.getUUID("taunt_owner"));
                if (owner == null || !owner.isAlive()) continue;
                if (mob.distanceToSqr(owner) > 400.0) continue;

                if (mob.getTarget() != owner) {
                    mob.setTarget(owner);
                }
            }
        }
    }
    // ===== I Carry, We Win =====

    private static int getHiddenMmr(Player player) {
        return bumpItemInt(player, Moditems.Carry_Win.get(),
                ModDataComponents.HIDDEN_MMR.get(), 0, 300);
    }

    private static void addHiddenMmr(Player player, int delta) {
        int before = getHiddenMmr(player);
        int after = bumpItemInt(player, Moditems.Carry_Win.get(),
                ModDataComponents.HIDDEN_MMR.get(), delta, 300);

        mirrorCarry(player, after);

        if (before < 60 && after >= 60) {
            refreshGodmode(player, after);
        }
    }

    private static void mirrorCarry(Player player, int value) {
        var curiosOpt = CuriosApi.getCuriosInventory(player);
        if (curiosOpt.isEmpty()) return;

        for (var handler : curiosOpt.get().getCurios().values()) {
            var stacks = handler.getStacks();
            for (int i = 0; i < stacks.getSlots(); i++) {
                var stack = stacks.getStackInSlot(i);
                if (!stack.is(Moditems.Carry_Win.get())) continue;
                stack.set(ModDataComponents.HIDDEN_MMR.get(), value);
            }
        }
    }

    /** 隐藏分 ≥60 → 挂【无敌玩家】并维持移速加成 */
    private static void refreshGodmode(Player player, int mmr) {
        var speedAttr = player.getAttribute(
                net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED);
        if (speedAttr == null) return;

        var speedId = net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(
                MOD_ID, "carry_godmode_speed");

        if (mmr >= 60) {
            if (!player.hasEffect(ModEffects.GODMODE_PLAYER)) {
                player.addEffect(new MobEffectInstance(ModEffects.GODMODE_PLAYER,
                        MobEffectInstance.INFINITE_DURATION, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));
            }
            speedAttr.addOrUpdateTransientModifier(
                    new net.minecraft.world.entity.ai.attributes.AttributeModifier(
                            speedId, 1.00,
                            net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL));
        } else {
            player.removeEffect(ModEffects.GODMODE_PLAYER);
            speedAttr.removeModifier(speedId);
        }
    }

    /** 无敌玩家：佩戴者与 5 格内队友免疫负面效果 */
    private void onCarryDebuffImmune(net.neoforged.neoforge.event.entity.living.MobEffectEvent.Applicable event) {
        var effect = event.getEffectInstance().getEffect().value();
        if (!effect.getCategory().equals(net.minecraft.world.effect.MobEffectCategory.HARMFUL)) return;

        var entity = event.getEntity();
        if (entity.level().isClientSide()) return;
        if (!(entity instanceof Player player)) return;

        // 本人佩戴且有【无敌玩家】：免疫
        if (countCharmItems(player, Moditems.Carry_Win.get()) > 0
                && player.hasEffect(ModEffects.GODMODE_PLAYER)) {
            event.setResult(net.neoforged.neoforge.event.entity.living.MobEffectEvent.Applicable.Result.DO_NOT_APPLY);
            return;
        }

        // 5 格内存在开启无敌玩家的佩戴者
        for (Player owner : entity.level().getEntitiesOfClass(
                Player.class, entity.getBoundingBox().inflate(5.0))) {
            if (countCharmItems(owner, Moditems.Carry_Win.get()) == 0) continue;
            if (!owner.hasEffect(ModEffects.GODMODE_PLAYER)) continue;
            if (entity.distanceToSqr(owner) > 25.0) continue;

            event.setResult(net.neoforged.neoforge.event.entity.living.MobEffectEvent.Applicable.Result.DO_NOT_APPLY);
            return;
        }
    }
    /** 每秒维护【无敌玩家】状态与隐藏分镜像 */
    private void onCarryTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return;
        if (player.tickCount % 20 != 0) return;
        if (countCharmItems(player, Moditems.Carry_Win.get()) == 0) {
            // 未佩戴：清掉无敌玩家与移速
            refreshGodmode(player, 0);
            return;
        }

        int mmr = getHiddenMmr(player);
        mirrorCarry(player, mmr);
        refreshGodmode(player, mmr);

        // 每 20 秒获得 10 秒【好活当赏】
        if (player.hasEffect(ModEffects.CERTIFIED_BANGER)) return;

        var data = player.getPersistentData();
        long now = player.level().getGameTime();
        long next = data.getLong("carry_next");

        if (next <= 0L) {
            data.putLong("carry_next", now + 400);
            return;
        }
        if (now < next) return;

        player.addEffect(new MobEffectInstance(ModEffects.CERTIFIED_BANGER, 200, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));
        data.putLong("carry_next", now + 400);
    }

    /** 吃食物/喝药水 +1 */
    private void onCarryUseItem(net.neoforged.neoforge.event.entity.living.LivingEntityUseItemEvent.Finish event) {
        if (!(event.getEntity() instanceof Player player)) return;
        if (player.level().isClientSide()) return;
        if (countCharmItems(player, Moditems.Carry_Win.get()) == 0) return;

        var stack = event.getItem();
        boolean food = stack.has(net.minecraft.core.component.DataComponents.FOOD);
        boolean potion = stack.getItem() instanceof net.minecraft.world.item.PotionItem
                || stack.getItem() instanceof net.minecraft.world.item.ThrowablePotionItem;

        if (food || potion) {
            addHiddenMmr(player, 1);
        }
    }

    /** 受击 +1 */
    private void onCarryHurt(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        if (!(event.getEntity() instanceof Player player)) return;
        if (player.level().isClientSide()) return;
        if (countCharmItems(player, Moditems.Carry_Win.get()) == 0) return;

        addHiddenMmr(player, 1);
    }

    /** 攻击：+1 隐藏分；无敌玩家时额外 90%、随机事件、340% 范围 */
    private void onCarryAttack(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        if (!(event.getSource().getEntity() instanceof Player player)) return;
        if (player == event.getEntity()) return;
        if (player.level().isClientSide()) return;
        if (!(player.level() instanceof ServerLevel level)) return;
        if (!(event.getEntity() instanceof net.minecraft.world.entity.LivingEntity target)) return;
        if (countCharmItems(player, Moditems.Carry_Win.get()) == 0) return;

        addHiddenMmr(player, 1);

        int mmr = getHiddenMmr(player);
        boolean godmode = mmr >= 60;
        boolean banger = player.hasEffect(ModEffects.CERTIFIED_BANGER);

        float attack = (float) player.getAttributeValue(
                net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE);

        if (godmode) {
            hurtThroughArmor(target, attack * 0.90f, player);
            // 随机事件已在 onCarryAttackPre 中处理
        }

        if (banger) {
            hurtThroughArmor(target, attack * 0.40f, player);
        }

        if (!godmode) return;

        // 340% 范围伤害，每 60 点隐藏分 +15%（最多算到 120 点）
        int stacks = Math.min(mmr, 120) / 60;
        float multiplier = 3.40f * (1.0f + 0.15f * stacks);

        double cx = target.getX(), cy = target.getY(), cz = target.getZ();
        for (var other : level.getEntitiesOfClass(
                net.minecraft.world.entity.LivingEntity.class,
                new net.minecraft.world.phys.AABB(cx - 5, cy - 5, cz - 5, cx + 5, cy + 5, cz + 5))) {
            if (!other.isAlive() || other == target || other == player) continue;
            if (other.distanceToSqr(cx, cy, cz) > 25.0) continue;
            if (other instanceof Player p && getAllies(player, 5.0).contains(p)) continue;
            if (other instanceof net.minecraft.world.entity.OwnableEntity ownable
                    && ownable.getOwner() != null) continue;

            hurtThroughArmor(other, attack * multiplier, player);
            carryParticles(level, other);
        }

        hurtThroughArmor(target, attack * multiplier, player);
        carryParticles(level, target);
    }

    /** 无敌玩家：攻击时随机三种事件之一（在伤害结算前处理） */
    private void onCarryAttackPre(net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent event) {
        if (event.getSource().is(net.minecraft.tags.DamageTypeTags.BYPASSES_ARMOR)) return;   // 真实伤害不需要穿透补偿
        if (!(event.getSource().getEntity() instanceof Player player)) return;
        if (player == event.getEntity()) return;
        if (player.level().isClientSide()) return;
        if (!(event.getEntity() instanceof net.minecraft.world.entity.LivingEntity target)) return;
        if (countCharmItems(player, Moditems.Carry_Win.get()) == 0) return;
        if (getHiddenMmr(player) < 60) return;

        int roll = player.getRandom().nextInt(3);

        if (roll == 0) {
            // 本次攻击无视目标 20% 护甲
            float armor = (float) target.getAttributeValue(
                    net.minecraft.world.entity.ai.attributes.Attributes.ARMOR);
            if (armor <= 0.0f) return;

            float toughness = (float) target.getAttributeValue(
                    net.minecraft.world.entity.ai.attributes.Attributes.ARMOR_TOUGHNESS);

            float afterArmor = net.minecraft.world.damagesource.CombatRules.getDamageAfterAbsorb(
                    target, event.getAmount(), event.getSource(), armor * 0.8f, toughness);
            float needed = solveOriginalDamage(target, event.getSource(), afterArmor, armor, toughness);
            event.setAmount(Math.max(needed, 0.0f));
        } else if (roll == 1) {
            restoreFood(player, 4);
        } else {
            player.addEffect(new MobEffectInstance(ModEffects.CERTIFIED_BANGER, 60, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));
        }
    }
    /** 淡青色 + 淡紫色粒子 */
    private static void carryParticles(ServerLevel level, net.minecraft.world.entity.Entity entity) {
        level.sendParticles(
                new net.minecraft.core.particles.DustParticleOptions(
                        new org.joml.Vector3f(0.55f, 0.95f, 1.0f), 1.6f),
                entity.getX(), entity.getY() + 1.0, entity.getZ(), 30, 0.8, 1.0, 0.8, 0.05);
        level.sendParticles(
                new net.minecraft.core.particles.DustParticleOptions(
                        new org.joml.Vector3f(0.75f, 0.6f, 1.0f), 1.6f),
                entity.getX(), entity.getY() + 1.0, entity.getZ(), 30, 0.8, 1.0, 0.8, 0.05);
    }

    /** 【好活当赏】结束：6 次随机 90% */
    private void onCarryBangerExpired(net.neoforged.neoforge.event.entity.living.MobEffectEvent.Expired event) {
        var inst = event.getEffectInstance();
        if (inst == null) return;
        if (inst.getEffect().value() != ModEffects.CERTIFIED_BANGER.value()) return;
        if (!(event.getEntity() instanceof Player player)) return;
        if (player.level().isClientSide()) return;
        if (!(player.level() instanceof ServerLevel level)) return;
        if (countCharmItems(player, Moditems.Carry_Win.get()) == 0) return;

        float attack = (float) player.getAttributeValue(
                net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE);

        double cx = player.getX(), cy = player.getY(), cz = player.getZ();
        java.util.List<net.minecraft.world.entity.LivingEntity> targets = new java.util.ArrayList<>();

        for (var other : level.getEntitiesOfClass(
                net.minecraft.world.entity.LivingEntity.class,
                new net.minecraft.world.phys.AABB(cx - 5, cy - 5, cz - 5, cx + 5, cy + 5, cz + 5))) {
            if (!other.isAlive() || other == player) continue;
            if (other.distanceToSqr(cx, cy, cz) > 25.0) continue;
            if (other instanceof Player p && getAllies(player, 5.0).contains(p)) continue;
            if (other instanceof net.minecraft.world.entity.OwnableEntity ownable
                    && ownable.getOwner() != null) continue;
            targets.add(other);
        }

        for (int i = 0; i < 6; i++) {
            java.util.List<net.minecraft.world.entity.LivingEntity> alive = new java.util.ArrayList<>();
            for (var target : targets) {
                if (target.isAlive()) alive.add(target);
            }
            if (alive.isEmpty()) break;

            var picked = alive.get(player.getRandom().nextInt(alive.size()));
            hurtThroughArmor(picked, attack * 0.90f, player);
        }
    }
    // ===== Youth: Halcyon Evermore =====

    /** 粉色粒子 */
    private static void youthParticles(ServerLevel level, net.minecraft.world.entity.Entity entity, int amount) {
        level.sendParticles(
                new net.minecraft.core.particles.DustParticleOptions(
                        new org.joml.Vector3f(1.0f, 0.55f, 0.80f), 1.6f),
                entity.getX(), entity.getY() + 1.0, entity.getZ(),
                amount, 1.0, 1.2, 1.0, 0.05);
    }

    /** 竖状螺旋粉色粒子：半径 5 的圆周上，浓到看不见里面 */
    private static void youthSpiralParticles(ServerLevel level, net.minecraft.world.entity.Entity center) {
        double baseX = center.getX();
        double baseZ = center.getZ();
        double baseY = center.getY();

        var random = center.level().getRandom();
        var dust = new net.minecraft.core.particles.DustParticleOptions(
                new org.joml.Vector3f(1.0f, 0.5f, 0.85f), 1.9f);

        // 主环：36 根柱，每层 3 颗
        emitSpiralRing(level, dust, baseX, baseY, baseZ, 5.0, 36, 18, 3, random);
        // 内环：半径 4.5，错开半格，每层 2 颗（增加厚度）
        emitSpiralRing(level, dust, baseX, baseY, baseZ, 4.5, 36, 18, 2, random);

        // 地面圆环
        for (int i = 0; i < 120; i++) {
            double a = Math.PI * 2 * i / 120.0;
            double px = baseX + Math.cos(a) * 5.0;
            double pz = baseZ + Math.sin(a) * 5.0;
            level.sendParticles(dust, px, baseY + 0.2, pz, 2, 0.08, 0.08, 0.08, 0.0);
        }
    }

    /** 沿圆周生成一圈竖状螺旋柱 */
    private static void emitSpiralRing(ServerLevel level,
                                       net.minecraft.core.particles.DustParticleOptions dust,
                                       double baseX, double baseY, double baseZ,
                                       double radius, int columns, int layers, int perPoint,
                                       net.minecraft.util.RandomSource random) {
        for (int column = 0; column < columns; column++) {
            double angle = Math.PI * 2 * column / columns;
            double cx = baseX + Math.cos(angle) * radius;
            double cz = baseZ + Math.sin(angle) * radius;

            double spiralRadius = 0.3 + random.nextDouble() * 0.3;
            double startAngle = random.nextDouble() * Math.PI * 2;

            for (int y = 0; y < layers; y++) {
                double a = startAngle + y * 0.45;
                double px = cx + Math.cos(a) * spiralRadius;
                double pz = cz + Math.sin(a) * spiralRadius;

                level.sendParticles(dust, px, baseY + 0.15 + y * 0.35, pz,
                        perPoint, 0.12, 0.12, 0.12, 0.01);
            }
        }
    }
    private static java.util.List<net.minecraft.world.entity.LivingEntity> youthTargets(Player player,
                                                                                        ServerLevel level) {
        java.util.List<net.minecraft.world.entity.LivingEntity> result = new java.util.ArrayList<>();

        double cx = player.getX(), cy = player.getY(), cz = player.getZ();
        for (var other : level.getEntitiesOfClass(
                net.minecraft.world.entity.LivingEntity.class,
                new net.minecraft.world.phys.AABB(cx - 5, cy - 5, cz - 5, cx + 5, cy + 5, cz + 5))) {
            if (!other.isAlive() || other == player) continue;
            if (other.distanceToSqr(cx, cy, cz) > 25.0) continue;
            if (other instanceof Player p && getAllies(player, 5.0).contains(p)) continue;
            if (other instanceof net.minecraft.world.entity.OwnableEntity ownable
                    && ownable.getOwner() != null) continue;
            result.add(other);
        }
        return result;
    }

    /** 每 20 秒获得 10 秒【好活当赏】 */
    private void onYouthTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return;
        if (player.tickCount % 20 != 0) return;
        if (countCharmItems(player, Moditems.Youth_Halcyon_Evermore.get()) == 0) return;
        if (player.hasEffect(ModEffects.CERTIFIED_BANGER)) return;

        var data = player.getPersistentData();
        long now = player.level().getGameTime();
        long next = data.getLong("youth_next");

        if (next <= 0L) {
            data.putLong("youth_next", now + 400);
            return;
        }
        if (now < next) return;

        player.addEffect(new MobEffectInstance(ModEffects.CERTIFIED_BANGER, 200, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));
        data.putLong("youth_next", now + 400);
    }

    /** 攻击：【狐狸老师】追加攻击 100% + 回 10 饥饿 */
    private void onYouthAttack(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        if (!(event.getSource().getEntity() instanceof Player player)) return;
        if (player == event.getEntity()) return;
        if (player.level().isClientSide()) return;
        if (!(player.level() instanceof ServerLevel level)) return;
        if (countCharmItems(player, Moditems.Youth_Halcyon_Evermore.get()) == 0) return;

        float attack = (float) player.getAttributeValue(
                net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE);

        boolean banger = player.hasEffect(ModEffects.CERTIFIED_BANGER);

        for (var target : youthTargets(player, level)) {
            hurtThroughArmor(target, attack * 1.00f, player);
            if (banger) {
                hurtThroughArmor(target, attack * 0.25f, player);
            }
            youthParticles(level, target, 20);
        }

        restoreFood(player, 10);
    }

    /** C + 右键：消耗 50% 饥饿，160% 范围 + 5 次随机 120% */
    public static void castYouthNova(Player player) {
        if (!(player.level() instanceof ServerLevel level)) return;
        if (countCharmItems(player, Moditems.Youth_Halcyon_Evermore.get()) == 0) return;

        var food = player.getFoodData();
        food.setFoodLevel(Math.max(0, food.getFoodLevel() / 2));

        float attack = (float) player.getAttributeValue(
                net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE);

        boolean banger = player.hasEffect(ModEffects.CERTIFIED_BANGER);

        var targets = youthTargets(player, level);
        if (targets.isEmpty()) return;

        for (var target : targets) {
            hurtThroughArmor(target, attack * 1.60f, player);
            if (banger) {
                hurtThroughArmor(target, attack * 0.24f, player);
            }
        }

        youthSpiralParticles(level, player);

        for (int i = 0; i < 5; i++) {
            java.util.List<net.minecraft.world.entity.LivingEntity> alive = new java.util.ArrayList<>();
            for (var target : targets) {
                if (target.isAlive()) alive.add(target);
            }
            if (alive.isEmpty()) break;

            var picked = alive.get(player.getRandom().nextInt(alive.size()));
            hurtThroughArmor(picked, attack * 1.20f, player);
            if (banger) {
                hurtThroughArmor(picked, attack * 0.28f, player);
            }
        }
    }

    /** 【好活当赏】结束：粉色粒子 + 110% 范围伤害 */
    private void onYouthBangerExpired(net.neoforged.neoforge.event.entity.living.MobEffectEvent.Expired event) {
        var inst = event.getEffectInstance();
        if (inst == null) return;
        if (inst.getEffect().value() != ModEffects.CERTIFIED_BANGER.value()) return;
        if (!(event.getEntity() instanceof Player player)) return;
        if (player.level().isClientSide()) return;
        if (!(player.level() instanceof ServerLevel level)) return;
        if (countCharmItems(player, Moditems.Youth_Halcyon_Evermore.get()) == 0) return;

        float attack = (float) player.getAttributeValue(
                net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE);

        youthParticles(level, player, 80);

        for (var target : youthTargets(player, level)) {
            hurtThroughArmor(target, attack * 1.10f, player);
            youthParticles(level, target, 25);
        }
    }
    // ===== Rancor: Enmity Reprisal =====

    /** 饲饵减护甲（UUID → 到期时间） */
    private static final java.util.Map<java.util.UUID, Long> BAIT_ARMOR = new java.util.HashMap<>();

    private static int getRancorCharges(Player player) {
        return bumpItemInt(player, Moditems.Rancor_Enmity_Reprisal.get(),
                ModDataComponents.RANCOR_CHARGES.get(), 0, 3);
    }

    private static void addRancorCharges(Player player, int delta) {
        bumpItemInt(player, Moditems.Rancor_Enmity_Reprisal.get(),
                ModDataComponents.RANCOR_CHARGES.get(), delta, 3);
        mirrorRancor(player);
    }

    private static int getGluttony(Player player) {
        return bumpItemInt(player, Moditems.Rancor_Enmity_Reprisal.get(),
                ModDataComponents.GLUTTONY_STACKS.get(), 0, 12);
    }

    private static void addGluttony(Player player, int delta) {
        bumpItemInt(player, Moditems.Rancor_Enmity_Reprisal.get(),
                ModDataComponents.GLUTTONY_STACKS.get(), delta, 12);
        mirrorRancor(player);
    }

    private static void mirrorRancor(Player player) {
        int charges = bumpItemInt(player, Moditems.Rancor_Enmity_Reprisal.get(),
                ModDataComponents.RANCOR_CHARGES.get(), 0, 3);
        int gluttony = bumpItemInt(player, Moditems.Rancor_Enmity_Reprisal.get(),
                ModDataComponents.GLUTTONY_STACKS.get(), 0, 12);

        var curiosOpt = CuriosApi.getCuriosInventory(player);
        if (curiosOpt.isEmpty()) return;
        for (var handler : curiosOpt.get().getCurios().values()) {
            var stacks = handler.getStacks();
            for (int i = 0; i < stacks.getSlots(); i++) {
                var stack = stacks.getStackInSlot(i);
                if (!stack.is(Moditems.Rancor_Enmity_Reprisal.get())) continue;
                stack.set(ModDataComponents.RANCOR_CHARGES.get(), charges);
                stack.set(ModDataComponents.GLUTTONY_STACKS.get(), gluttony);
            }
        }
    }

    private static void applyBaitArmor(net.minecraft.world.entity.LivingEntity victim, long durationTicks) {
        var armorAttr = victim.getAttribute(
                net.minecraft.world.entity.ai.attributes.Attributes.ARMOR);
        if (armorAttr == null) return;

        var id = net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(
                MOD_ID, "rancor_bait_armor");

        armorAttr.addOrUpdateTransientModifier(new net.minecraft.world.entity.ai.attributes.AttributeModifier(
                id, -0.40, net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL));

        BAIT_ARMOR.put(victim.getUUID(), victim.level().getGameTime() + durationTicks);
    }

    /** 竖状螺旋紫色 + 黑色粒子 */
    private static void rancorParticles(ServerLevel level, net.minecraft.world.entity.Entity entity) {
        double x = entity.getX();
        double z = entity.getZ();

        for (int i = 0; i < 10; i++) {
            double angle = Math.toRadians(i * 36);
            double radius = 0.6;

            double px = x + Math.cos(angle) * radius;
            double pz = z + Math.sin(angle) * radius;

            for (int y = 0; y < 8; y++) {
                level.sendParticles(
                        new net.minecraft.core.particles.DustParticleOptions(
                                new org.joml.Vector3f(0.55f, 0.2f, 0.75f), 1.5f),
                        px, entity.getY() + 0.2 + y * 0.35, pz,
                        1, 0.05, 0.05, 0.05, 0.0);
            }
        }

        level.sendParticles(
                new net.minecraft.core.particles.DustParticleOptions(
                        new org.joml.Vector3f(0.05f, 0.05f, 0.05f), 1.6f),
                x, entity.getY() + 1.0, z, 40, 0.8, 1.2, 0.8, 0.05);
    }

    /** 佩戴者攻击：施加【饲饵】、造成 200%，已有时额外 100% + 回 2 饥饿，并获得 1 充能 */
    private void onRancorAttack(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        if (!(event.getSource().getEntity() instanceof Player player)) return;
        if (player == event.getEntity()) return;
        if (player.level().isClientSide()) return;
        if (!(event.getEntity() instanceof net.minecraft.world.entity.LivingEntity target)) return;
        if (countCharmItems(player, Moditems.Rancor_Enmity_Reprisal.get()) == 0) return;

        float attack = (float) player.getAttributeValue(
                net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE);

        boolean alreadyBait = target.hasEffect(ModEffects.BAIT);

        hurtThroughArmor(target, attack * 2.00f, player);

        if (alreadyBait) {
            hurtThroughArmor(target, attack * 1.00f, player);
            restoreFood(player, 2);
        }

        target.addEffect(new MobEffectInstance(ModEffects.BAIT, 1200, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()), player);
        applyBaitArmor(target, 1200);

        addRancorCharges(player, 1);
    }

    /** 队友攻击【饲饵】：佩戴者回 8 饥饿，消耗 1 充能追加 200%，并 +2【婪酣】 */
    private void onRancorAllyBaitHit(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        if (!(event.getSource().getEntity() instanceof net.minecraft.world.entity.LivingEntity attacker)) return;
        if (attacker == event.getEntity()) return;
        if (attacker.level().isClientSide()) return;
        if (!(event.getEntity() instanceof net.minecraft.world.entity.LivingEntity target)) return;
        if (target.isDeadOrDying()) return;
        if (!target.hasEffect(ModEffects.BAIT)) return;
        if (!(attacker.level() instanceof ServerLevel level)) return;

        for (Player owner : attacker.level().getEntitiesOfClass(
                Player.class, attacker.getBoundingBox().inflate(5.0))) {
            if (owner == attacker) continue;
            if (countCharmItems(owner, Moditems.Rancor_Enmity_Reprisal.get()) == 0) continue;
            if (attacker.distanceToSqr(owner) > 25.0) continue;
            if (!isAllyAttacker(owner, attacker)) continue;

            restoreFood(owner, 8);

            if (getRancorCharges(owner) <= 0) return;
            addRancorCharges(owner, -1);

            float attackPower = (float) owner.getAttributeValue(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE);
            hurtThroughArmor(target, attackPower * 2.00f, owner);
            rancorParticles(level, target);

            addGluttony(owner, 2);
            return;
        }
    }

    /** 每秒：维护饲饵减护甲 */
    private void onRancorTick(net.neoforged.neoforge.event.tick.ServerTickEvent.Post event) {
        var server = event.getServer();
        if (server.getTickCount() % 20 != 0) return;   // 每秒执行一次，避免每 tick 扫描
        long now = server.overworld().getGameTime();

        var iterator = BAIT_ARMOR.entrySet().iterator();
        while (iterator.hasNext()) {
            var entry = iterator.next();
            if (now < entry.getValue()) continue;

            for (var level : server.getAllLevels()) {
                var entity = level.getEntity(entry.getKey());
                if (!(entity instanceof net.minecraft.world.entity.LivingEntity living)) continue;

                if (living.hasEffect(ModEffects.BAIT)) continue;   // 仍持有饲饵，继续生效

                var armorAttr = living.getAttribute(
                        net.minecraft.world.entity.ai.attributes.Attributes.ARMOR);
                if (armorAttr != null) {
                    armorAttr.removeModifier(
                            net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(
                                    MOD_ID, "rancor_bait_armor"));
                }
                iterator.remove();
                break;
            }
        }
    }

    /** C + 右键：对全部【饲饵】目标造成 400%，并消耗【婪酣】追加 200% */
    public static void castRancorNova(Player player) {
        if (!(player.level() instanceof ServerLevel level)) return;
        if (countCharmItems(player, Moditems.Rancor_Enmity_Reprisal.get()) == 0) return;

        float attack = (float) player.getAttributeValue(
                net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE);

        java.util.List<net.minecraft.world.entity.LivingEntity> baits = new java.util.ArrayList<>();

        for (var other : level.getEntitiesOfClass(
                net.minecraft.world.entity.LivingEntity.class,
                player.getBoundingBox().inflate(32.0))) {
            if (!other.isAlive()) continue;
            if (!other.hasEffect(ModEffects.BAIT)) continue;
            baits.add(other);
        }

        if (baits.isEmpty()) return;

        for (var bait : baits) {
            hurtThroughArmor(bait, attack * 4.00f, player);
            rancorParticles(level, bait);
        }

        addRancorCharges(player, 3);

        // 每 4 层【婪酣】追加一次 200%
        int gluttony = getGluttony(player);
        while (gluttony >= 4) {
            gluttony -= 4;
            addGluttony(player, -4);

            for (var bait : baits) {
                if (!bait.isAlive()) continue;
                hurtThroughArmor(bait, attack * 2.00f, player);
            }
        }
    }
    // ===== Behold Wherever Light Unfolds =====

    /** 每 20 tick：给佩戴者与 5 格内队友【爻光·穿透强化】；每 20 秒给佩戴者【好活当赏】 */
    private void onBeholdTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return;
        if (player.tickCount % 20 != 0) return;
        if (countCharmItems(player, Moditems.Behold_Wherever_Light_Unfolds.get()) == 0) return;

        // 爻光·穿透强化（15 秒，持续刷新）
        var yao = player.getEffect(ModEffects.YAO_GUANG_PEN);
        if (yao == null || yao.getDuration() <= 60) {
            player.addEffect(new MobEffectInstance(ModEffects.YAO_GUANG_PEN, 300, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));
        }

        for (var ally : getAllies(player, 5.0)) {
            if (ally == player) continue;
            if (ally.distanceToSqr(player) > 25.0) continue;

            var allyYao = ally.getEffect(ModEffects.YAO_GUANG_PEN);
            if (allyYao == null || allyYao.getDuration() <= 60) {
                ally.addEffect(new MobEffectInstance(ModEffects.YAO_GUANG_PEN, 300, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()), player);
            }
        }

        // 每 20 秒获得 10 秒【好活当赏】
        if (player.hasEffect(ModEffects.CERTIFIED_BANGER)) return;

        var data = player.getPersistentData();
        long now = player.level().getGameTime();
        long next = data.getLong("behold_next");

        if (next <= 0L) {
            data.putLong("behold_next", now + 400);
            return;
        }
        if (now < next) return;

        player.addEffect(new MobEffectInstance(ModEffects.CERTIFIED_BANGER, 200, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));
        data.putLong("behold_next", now + 400);
    }

    /** 爻光·穿透强化：攻击无视 20% 护甲 */
    private void onBeholdArmorPen(net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent event) {
        if (event.getSource().is(net.minecraft.tags.DamageTypeTags.BYPASSES_ARMOR)) return;   // 真实伤害不需要穿透补偿
        if (!(event.getSource().getEntity() instanceof Player attacker)) return;
        if (attacker.level().isClientSide()) return;
        if (attacker == event.getEntity()) return;
        if (!attacker.hasEffect(ModEffects.YAO_GUANG_PEN)) return;

        var target = event.getEntity();
        float fullArmor = (float) target.getAttributeValue(
                net.minecraft.world.entity.ai.attributes.Attributes.ARMOR);
        if (fullArmor <= 0.0f) return;

        float toughness = (float) target.getAttributeValue(
                net.minecraft.world.entity.ai.attributes.Attributes.ARMOR_TOUGHNESS);

        float afterArmor = net.minecraft.world.damagesource.CombatRules.getDamageAfterAbsorb(
                target, event.getAmount(), event.getSource(), fullArmor * 0.8f, toughness);
        float needed = solveOriginalDamage(target, event.getSource(), afterArmor, fullArmor, toughness);
        event.setAmount(Math.max(needed, 0.0f));
    }

    /** 凶星低语：受到的伤害提高 16% */
    private void onSinisterWhisperHurt(net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent event) {
        var victim = event.getEntity();
        if (victim.level().isClientSide()) return;
        if (!victim.hasEffect(ModEffects.SINISTER_WHISPER)) return;

        event.setAmount(event.getAmount() * 1.16f);
    }

    /** 持有【好活当赏】时：佩戴者与队友攻击额外造成 20% 攻击力伤害 */
    private void onBeholdBonusHit(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        if (!(event.getSource().getEntity() instanceof net.minecraft.world.entity.LivingEntity attacker)) return;
        if (attacker == event.getEntity()) return;
        if (attacker.level().isClientSide()) return;
        if (!(event.getEntity() instanceof net.minecraft.world.entity.LivingEntity target)) return;
        if (target.isDeadOrDying()) return;

        Player owner = null;

        if (attacker instanceof Player attackerPlayer
                && countCharmItems(attackerPlayer, Moditems.Behold_Wherever_Light_Unfolds.get()) > 0
                && attacker.hasEffect(ModEffects.CERTIFIED_BANGER)) {
            owner = attackerPlayer;
        } else {
            for (Player nearby : attacker.level().getEntitiesOfClass(
                    Player.class, attacker.getBoundingBox().inflate(5.0))) {
                if (countCharmItems(nearby, Moditems.Behold_Wherever_Light_Unfolds.get()) == 0) continue;
                if (!nearby.hasEffect(ModEffects.CERTIFIED_BANGER)) continue;
                if (attacker.distanceToSqr(nearby) > 25.0) continue;
                if (!isAllyAttacker(nearby, attacker)) continue;

                owner = nearby;
                break;
            }
        }

        if (owner == null) return;

        float attack = (float) attacker.getAttributeValue(
                net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE);
        hurtThroughArmor(target, attack * 0.20f, owner);
    }

    /** 【好活当赏】结束：100% 范围伤害 + 5 次 20% 随机 + 施加【凶星低语】 */
    private void onBeholdBangerExpired(net.neoforged.neoforge.event.entity.living.MobEffectEvent.Expired event) {
        var inst = event.getEffectInstance();
        if (inst == null) return;
        if (inst.getEffect().value() != ModEffects.CERTIFIED_BANGER.value()) return;
        if (!(event.getEntity() instanceof Player player)) return;
        if (player.level().isClientSide()) return;
        if (!(player.level() instanceof ServerLevel level)) return;
        if (countCharmItems(player, Moditems.Behold_Wherever_Light_Unfolds.get()) == 0) return;

        float attack = (float) player.getAttributeValue(
                net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE);

        double cx = player.getX(), cy = player.getY(), cz = player.getZ();

        java.util.List<net.minecraft.world.entity.LivingEntity> targets = new java.util.ArrayList<>();
        for (var other : level.getEntitiesOfClass(
                net.minecraft.world.entity.LivingEntity.class,
                new net.minecraft.world.phys.AABB(cx - 5, cy - 5, cz - 5, cx + 5, cy + 5, cz + 5))) {
            if (!other.isAlive() || other == player) continue;
            if (other.distanceToSqr(cx, cy, cz) > 25.0) continue;
            if (other instanceof Player p && getAllies(player, 5.0).contains(p)) continue;
            if (other instanceof net.minecraft.world.entity.OwnableEntity ownable
                    && ownable.getOwner() != null) continue;
            targets.add(other);
        }

        if (targets.isEmpty()) return;

        for (var target : targets) {
            hurtThroughArmor(target, attack * 1.00f, player);
            target.addEffect(new MobEffectInstance(ModEffects.SINISTER_WHISPER, 300, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()), player);
        }

        for (int i = 0; i < 5; i++) {
            java.util.List<net.minecraft.world.entity.LivingEntity> alive = new java.util.ArrayList<>();
            for (var target : targets) {
                if (target.isAlive()) alive.add(target);
            }
            if (alive.isEmpty()) break;

            var picked = alive.get(player.getRandom().nextInt(alive.size()));
            hurtThroughArmor(picked, attack * 0.20f, player);
        }
    }
    // ===== Sleight of Sparx Hand =====

    /** 粉色粒子 + 无伤害爆炸特效 */
    private static void sparxParticles(ServerLevel level, net.minecraft.world.entity.Entity entity) {
        level.sendParticles(net.minecraft.core.particles.ParticleTypes.EXPLOSION_EMITTER,
                entity.getX(), entity.getY() + 1.0, entity.getZ(), 1, 0.0, 0.0, 0.0, 0.0);
        level.sendParticles(
                new net.minecraft.core.particles.DustParticleOptions(
                        new org.joml.Vector3f(1.0f, 0.55f, 0.85f), 1.6f),
                entity.getX(), entity.getY() + 1.0, entity.getZ(), 40, 1.0, 1.0, 1.0, 0.06);
    }

    /** 每 20 秒获得 10 秒【好活当赏】 */
    private void onSparxTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return;
        if (player.tickCount % 20 != 0) return;
        if (countCharmItems(player, Moditems.Sleight_Of_Sparx_Hand.get()) == 0) return;

        if (player.hasEffect(ModEffects.CERTIFIED_BANGER)) return;

        var data = player.getPersistentData();
        long next = data.getLong("sparx_next");
        long now = player.level().getGameTime();

        if (next <= 0L) {
            data.putLong("sparx_next", now + 400);
            return;
        }
        if (now < next) return;

        player.addEffect(new MobEffectInstance(ModEffects.CERTIFIED_BANGER, 200, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));
        data.putLong("sparx_next", now + 400);
    }

    /** 攻击：100% 主目标 + 3 格 50%；持有【好活当赏】时额外 40% / 20% */
    private void onSparxAttack(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        if (!(event.getSource().getEntity() instanceof Player player)) return;
        if (player == event.getEntity()) return;
        if (player.level().isClientSide()) return;
        if (!(player.level() instanceof ServerLevel level)) return;
        if (!(event.getEntity() instanceof net.minecraft.world.entity.LivingEntity target)) return;
        if (countCharmItems(player, Moditems.Sleight_Of_Sparx_Hand.get()) == 0) return;

        float attack = (float) player.getAttributeValue(
                net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE);

        boolean banger = player.hasEffect(ModEffects.CERTIFIED_BANGER);

        hurtThroughArmor(target, attack * (banger ? 1.40f : 1.00f), player);

        double cx = target.getX(), cy = target.getY(), cz = target.getZ();
        for (var other : level.getEntitiesOfClass(
                net.minecraft.world.entity.LivingEntity.class,
                new net.minecraft.world.phys.AABB(cx - 3, cy - 3, cz - 3, cx + 3, cy + 3, cz + 3))) {
            if (!other.isAlive() || other == target || other == player) continue;
            if (other.distanceToSqr(cx, cy, cz) > 9.0) continue;
            if (other instanceof Player p && getAllies(player, 5.0).contains(p)) continue;
            if (other instanceof net.minecraft.world.entity.OwnableEntity ownable
                    && ownable.getOwner() != null) continue;

            hurtThroughArmor(other, attack * (banger ? 0.70f : 0.50f), player);
        }
    }

    /** 【好活当赏】结束：20 次 50% 范围伤害 + 每次额外 25% 随机目标 */
    private void onSparxBangerExpired(net.neoforged.neoforge.event.entity.living.MobEffectEvent.Expired event) {
        var inst = event.getEffectInstance();
        if (inst == null) return;
        if (inst.getEffect().value() != ModEffects.CERTIFIED_BANGER.value()) return;
        if (!(event.getEntity() instanceof Player player)) return;
        if (player.level().isClientSide()) return;
        if (!(player.level() instanceof ServerLevel level)) return;
        if (countCharmItems(player, Moditems.Sleight_Of_Sparx_Hand.get()) == 0) return;

        float attack = (float) player.getAttributeValue(
                net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE);

        double cx = player.getX(), cy = player.getY(), cz = player.getZ();

        java.util.List<net.minecraft.world.entity.LivingEntity> targets = new java.util.ArrayList<>();
        for (var other : level.getEntitiesOfClass(
                net.minecraft.world.entity.LivingEntity.class,
                new net.minecraft.world.phys.AABB(cx - 5, cy - 5, cz - 5, cx + 5, cy + 5, cz + 5))) {
            if (!other.isAlive() || other == player) continue;
            if (other.distanceToSqr(cx, cy, cz) > 25.0) continue;
            if (other instanceof Player p && getAllies(player, 5.0).contains(p)) continue;
            if (other instanceof net.minecraft.world.entity.OwnableEntity ownable
                    && ownable.getOwner() != null) continue;
            targets.add(other);
        }

        if (targets.isEmpty()) return;

        for (int i = 0; i < 20; i++) {
            for (var target : targets) {
                if (!target.isAlive()) continue;
                hurtThroughArmor(target, attack * 0.50f, player);
            }

            java.util.List<net.minecraft.world.entity.LivingEntity> alive = new java.util.ArrayList<>();
            for (var target : targets) {
                if (target.isAlive()) alive.add(target);
            }
            if (!alive.isEmpty()) {
                var extra = alive.get(player.getRandom().nextInt(alive.size()));
                hurtThroughArmor(extra, attack * 0.25f, player);
            }
        }

        for (var target : targets) {
            if (target.isAlive()) sparxParticles(level, target);
        }

        restoreFood(player, 2);
    }
    // ===== Who's Afraid of Constance? =====

    /** C + 右键：指定【共舞者】 */
    public static void castDancePartner(Player player, int entityId) {
        if (!(player.level() instanceof ServerLevel level)) return;

        var item = Moditems.Who_Is_Afraid_Of_Constance.get();
        if (countCharmItems(player, item) == 0) return;

        var entity = level.getEntity(entityId);
        if (!(entity instanceof net.minecraft.world.entity.LivingEntity target)) return;
        if (target == player) return;

        var data = player.getPersistentData();

        if (data.hasUUID("dance_target")) {
            var old = level.getEntity(data.getUUID("dance_target"));
            if (old instanceof net.minecraft.world.entity.LivingEntity oldTarget) {
                oldTarget.removeEffect(ModEffects.DANCE_PARTNER);
            }
        }

        data.putUUID("dance_target", target.getUUID());
        target.addEffect(new MobEffectInstance(ModEffects.DANCE_PARTNER,
                MobEffectInstance.INFINITE_DURATION, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()), player);

        // 紫色粒子 + 火焰环境音
        level.sendParticles(
                new net.minecraft.core.particles.DustParticleOptions(
                        new org.joml.Vector3f(0.6f, 0.35f, 0.85f), 1.6f),
                target.getX(), target.getY() + target.getBbHeight() * 0.5, target.getZ(),
                70, 0.8, 1.0, 0.8, 0.05);

        level.playSound(null, target.getX(), target.getY(), target.getZ(),
                net.minecraft.sounds.SoundEvents.FIRE_AMBIENT,
                net.minecraft.sounds.SoundSource.PLAYERS, 1.2f, 1.0f);
    }

    private void onConstanceAttack(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        if (!(event.getSource().getEntity() instanceof net.minecraft.world.entity.LivingEntity attacker)) return;
        if (attacker == event.getEntity()) return;
        if (attacker.level().isClientSide()) return;
        if (!(event.getEntity() instanceof net.minecraft.world.entity.LivingEntity target)) return;
        if (target.isDeadOrDying()) return;

        // 佩戴者攻击：回满饥饿与饱食
        if (attacker instanceof Player wearerPlayer
                && countCharmItems(wearerPlayer, Moditems.Who_Is_Afraid_Of_Constance.get()) > 0) {
            var food = wearerPlayer.getFoodData();
            food.setFoodLevel(20);
            food.setSaturation(20.0f);
        }

        // 共舞者攻击 → 佩戴者追加 5 次 30%
        if (!attacker.hasEffect(ModEffects.DANCE_PARTNER)) return;

        var data = attacker.getPersistentData();
        if (!data.hasUUID("dance_owner")) return;
        if (!(attacker.level() instanceof ServerLevel level)) return;

        Player owner = level.getPlayerByUUID(data.getUUID("dance_owner"));
        if (owner == null) return;
        if (countCharmItems(owner, Moditems.Who_Is_Afraid_Of_Constance.get()) == 0) return;

        float attack = (float) owner.getAttributeValue(
                net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE);
        float damage = attack * 0.30f;

        for (int i = 0; i < 5; i++) {
            if (!target.isAlive()) break;
            hurtThroughArmor(target, damage, owner);
        }
    }

    /** 佩戴者与共舞者：攻击无视 60% 护甲 */
    private void onConstanceArmorPen(net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent event) {
        if (event.getSource().is(net.minecraft.tags.DamageTypeTags.BYPASSES_ARMOR)) return;   // 真实伤害不需要穿透补偿
        if (!(event.getSource().getEntity() instanceof net.minecraft.world.entity.LivingEntity attacker)) return;
        if (attacker.level().isClientSide()) return;
        if (attacker == event.getEntity()) return;

        boolean hasPen = (attacker instanceof Player attackerPlayer
                && countCharmItems(attackerPlayer, Moditems.Who_Is_Afraid_Of_Constance.get()) > 0)
                || attacker.hasEffect(ModEffects.DANCE_PARTNER);

        var target = event.getEntity();
        float fullArmor = (float) target.getAttributeValue(
                net.minecraft.world.entity.ai.attributes.Attributes.ARMOR);
        if (fullArmor <= 0.0f) return;

        float toughness = (float) target.getAttributeValue(
                net.minecraft.world.entity.ai.attributes.Attributes.ARMOR_TOUGHNESS);

        float afterArmor = net.minecraft.world.damagesource.CombatRules.getDamageAfterAbsorb(
                target, event.getAmount(), event.getSource(), fullArmor * 0.4f, toughness);
        float needed = solveOriginalDamage(target, event.getSource(), afterArmor, fullArmor, toughness);
        event.setAmount(Math.max(needed, 0.0f));
    }
    // ===== Amuse Me to the Fullest =====

    private static int getKingAmusement(Player player) {
        return bumpItemInt(player, Moditems.Amuse_Me_To_The_Fullest.get(),
                ModDataComponents.KING_AMUSEMENT.get(), 0, 10);
    }

    private static void addKingAmusement(Player player, int delta) {
        bumpItemInt(player, Moditems.Amuse_Me_To_The_Fullest.get(),
                ModDataComponents.KING_AMUSEMENT.get(), delta, 10);
        mirrorKing(player);
    }

    private static void mirrorKing(Player player) {
        int amusement = bumpItemInt(player, Moditems.Amuse_Me_To_The_Fullest.get(),
                ModDataComponents.KING_AMUSEMENT.get(), 0, 10);

        int linkage = countCharmItems(player, Moditems.Dragon_Reactor_Core.get()) > 0 ? 1 : 0;

        var curiosOpt = CuriosApi.getCuriosInventory(player);
        if (curiosOpt.isEmpty()) return;
        for (var handler : curiosOpt.get().getCurios().values()) {
            var stacks = handler.getStacks();
            for (int i = 0; i < stacks.getSlots(); i++) {
                var stack = stacks.getStackInSlot(i);
                if (!stack.is(Moditems.Amuse_Me_To_The_Fullest.get())) continue;
                stack.set(ModDataComponents.KING_AMUSEMENT.get(), amusement);
                stack.set(ModDataComponents.KING_LINKAGE.get(), linkage);
            }
        }
    }

    /** 金色竖线粒子 */
    private static void kingLineParticles(ServerLevel level, net.minecraft.world.entity.Entity entity, int columns) {
        double x = entity.getX();
        double z = entity.getZ();

        for (int c = 0; c < columns; c++) {
            double offsetX = (c - columns / 2.0) * 0.45;
            for (int y = 0; y < 10; y++) {
                level.sendParticles(
                        new net.minecraft.core.particles.DustParticleOptions(
                                new org.joml.Vector3f(1.0f, 0.85f, 0.3f), 1.6f),
                        x + offsetX, entity.getY() + y * 0.35, z,
                        1, 0.05, 0.05, 0.05, 0.0);
            }
        }
    }

    /** 5 格内队友攻击：佩戴者获得【王来背负】+1【兴致】 */
    private void onKingAllyHit(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        if (!(event.getSource().getEntity() instanceof net.minecraft.world.entity.LivingEntity attacker)) return;
        if (attacker == event.getEntity()) return;
        if (attacker.level().isClientSide()) return;

        for (Player owner : attacker.level().getEntitiesOfClass(
                Player.class, attacker.getBoundingBox().inflate(5.0))) {
            if (owner == attacker) continue;
            if (countCharmItems(owner, Moditems.Amuse_Me_To_The_Fullest.get()) == 0) continue;
            if (attacker.distanceToSqr(owner) > 25.0) continue;
            if (!isAllyAttacker(owner, attacker)) continue;

            owner.addEffect(new MobEffectInstance(ModEffects.KING_BURDEN, 300, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()), attacker);
            addKingAmusement(owner, 1);
        }
    }

    /** 每秒：移速按【兴致】提升；满 10 点触发【王来承认】 */
    private void onKingTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return;
        if (player.tickCount % 20 != 0) return;
        if (countCharmItems(player, Moditems.Amuse_Me_To_The_Fullest.get()) == 0) return;

        mirrorKing(player);

        int amusement = getKingAmusement(player);

        // 每点【兴致】+10% 移速
        var speedAttr = player.getAttribute(
                net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED);
        if (speedAttr != null) {
            var speedId = net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(
                    MOD_ID, "king_amusement_speed");
            if (amusement > 0) {
                speedAttr.addOrUpdateTransientModifier(new net.minecraft.world.entity.ai.attributes.AttributeModifier(
                        speedId, amusement * 0.10, net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL));
            } else {
                speedAttr.removeModifier(speedId);
            }
        }

        if (amusement < 10) return;

        addKingAmusement(player, -10);
        player.addEffect(new MobEffectInstance(ModEffects.KING_ACKNOWLEDGEMENT, 300, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));

        if (!(player.level() instanceof ServerLevel level)) return;

        float attack = (float) player.getAttributeValue(
                net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE);
        float damage = attack * 2.80f;

        double cx = player.getX(), cy = player.getY(), cz = player.getZ();
        for (var other : level.getEntitiesOfClass(
                net.minecraft.world.entity.LivingEntity.class,
                new net.minecraft.world.phys.AABB(cx - 5, cy - 5, cz - 5, cx + 5, cy + 5, cz + 5))) {
            if (!other.isAlive() || other == player) continue;
            if (other.distanceToSqr(cx, cy, cz) > 25.0) continue;
            if (other instanceof Player p && getAllies(player, 5.0).contains(p)) continue;
            if (other instanceof net.minecraft.world.entity.OwnableEntity ownable
                    && ownable.getOwner() != null) continue;

            hurtThroughArmor(other, damage, player);
            kingLineParticles(level, other, 5);
        }
    }

    /** 【王来承认】攻击无视 30% 护甲 */
    private void onKingArmorPen(net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent event) {
        if (event.getSource().is(net.minecraft.tags.DamageTypeTags.BYPASSES_ARMOR)) return;   // 真实伤害不需要穿透补偿
        if (!(event.getSource().getEntity() instanceof Player attacker)) return;
        if (attacker.level().isClientSide()) return;
        if (attacker == event.getEntity()) return;
        if (!attacker.hasEffect(ModEffects.KING_ACKNOWLEDGEMENT)) return;

        var target = event.getEntity();
        float fullArmor = (float) target.getAttributeValue(
                net.minecraft.world.entity.ai.attributes.Attributes.ARMOR);
        if (fullArmor <= 0.0f) return;

        float toughness = (float) target.getAttributeValue(
                net.minecraft.world.entity.ai.attributes.Attributes.ARMOR_TOUGHNESS);

        float afterArmor = net.minecraft.world.damagesource.CombatRules.getDamageAfterAbsorb(
                target, event.getAmount(), event.getSource(), fullArmor * 0.7f, toughness);
        float needed = solveOriginalDamage(target, event.getSource(), afterArmor, fullArmor, toughness);
        event.setAmount(Math.max(needed, 0.0f));
    }

    /** 联动「本王允许你进攻」：佩戴【龙之炉心】时累计 8 次攻击触发追加攻击 */
    private void onKingLinkageAttack(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        if (!(event.getSource().getEntity() instanceof Player player)) return;
        if (player == event.getEntity()) return;
        if (player.level().isClientSide()) return;
        if (!(player.level() instanceof ServerLevel level)) return;
        if (!(event.getEntity() instanceof net.minecraft.world.entity.LivingEntity target)) return;

        if (countCharmItems(player, Moditems.Amuse_Me_To_The_Fullest.get()) == 0) return;
        if (countCharmItems(player, Moditems.Dragon_Reactor_Core.get()) == 0) return;

        int count = bumpItemInt(player, Moditems.Amuse_Me_To_The_Fullest.get(),
                ModDataComponents.KING_ATTACK_COUNT.get(), 1, 8);

        if (count < 8) return;

        bumpItemInt(player, Moditems.Amuse_Me_To_The_Fullest.get(),
                ModDataComponents.KING_ATTACK_COUNT.get(), -8, 8);

        float attack = (float) player.getAttributeValue(
                net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE);
        float damage = attack * 10.00f;

        hurtThroughArmor(target, damage, player);

        level.sendParticles(net.minecraft.core.particles.ParticleTypes.EXPLOSION_EMITTER,
                target.getX(), target.getY() + 1.0, target.getZ(), 1, 0.0, 0.0, 0.0, 0.0);
        level.sendParticles(
                new net.minecraft.core.particles.DustParticleOptions(
                        new org.joml.Vector3f(1.0f, 0.85f, 0.3f), 1.8f),
                target.getX(), target.getY() + 1.0, target.getZ(), 140, 2.0, 1.5, 2.0, 0.08);

        double cx = target.getX(), cy = target.getY(), cz = target.getZ();
        for (var other : level.getEntitiesOfClass(
                net.minecraft.world.entity.LivingEntity.class,
                new net.minecraft.world.phys.AABB(cx - 5, cy - 5, cz - 5, cx + 5, cy + 5, cz + 5))) {
            if (!other.isAlive() || other == target || other == player) continue;
            if (other.distanceToSqr(cx, cy, cz) > 25.0) continue;
            if (other instanceof Player p && getAllies(player, 5.0).contains(p)) continue;
            if (other instanceof net.minecraft.world.entity.OwnableEntity ownable
                    && ownable.getOwner() != null) continue;

            hurtThroughArmor(other, damage, player);
        }

        addKingAmusement(player, 3);

        var food = player.getFoodData();
        food.setFoodLevel(20);
        food.setSaturation(20.0f);
    }
    // ===== Gem Magecraft =====

    /** 饰品自带 20 点；首次读取时初始化 */
    private static void ensureGemEnergy(Player player) {
        var curiosOpt = CuriosApi.getCuriosInventory(player);
        if (curiosOpt.isEmpty()) return;

        for (var handler : curiosOpt.get().getCurios().values()) {
            var stacks = handler.getStacks();
            for (int i = 0; i < stacks.getSlots(); i++) {
                var stack = stacks.getStackInSlot(i);
                if (!stack.is(Moditems.Gem_Magecraft.get())) continue;
                if (!stack.has(ModDataComponents.GEM_ENERGY.get())) {
                    stack.set(ModDataComponents.GEM_ENERGY.get(), 20);
                }
            }
        }
    }

    private static int getGemEnergy(Player player) {
        ensureGemEnergy(player);
        return bumpItemInt(player, Moditems.Gem_Magecraft.get(),
                ModDataComponents.GEM_ENERGY.get(), 0, 99);
    }

    private static void addGemEnergy(Player player, int delta) {
        bumpItemInt(player, Moditems.Gem_Magecraft.get(),
                ModDataComponents.GEM_ENERGY.get(), delta, 99);
        mirrorGem(player);
    }

    private static void mirrorGem(Player player) {
        int value = bumpItemInt(player, Moditems.Gem_Magecraft.get(),
                ModDataComponents.GEM_ENERGY.get(), 0, 99);

        var curiosOpt = CuriosApi.getCuriosInventory(player);
        if (curiosOpt.isEmpty()) return;
        for (var handler : curiosOpt.get().getCurios().values()) {
            var stacks = handler.getStacks();
            for (int i = 0; i < stacks.getSlots(); i++) {
                var stack = stacks.getStackInSlot(i);
                if (!stack.is(Moditems.Gem_Magecraft.get())) continue;
                stack.set(ModDataComponents.GEM_ENERGY.get(), value);
                stack.set(ModDataComponents.GEM_LINKAGE.get(),
                        countCharmItems(player, Moditems.Minds_Eye_True.get()) > 0 ? 1 : 0);
            }
        }
    }

    /** 佩戴者或 5 格内队友攻击：获得【远坂凛·爆伤强化】，佩戴者 +1 宝石能量 */
    private void onGemAttack(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        if (!(event.getSource().getEntity() instanceof net.minecraft.world.entity.LivingEntity attacker)) return;
        if (attacker == event.getEntity()) return;
        if (attacker.level().isClientSide()) return;

        // 自己佩戴（或宠物攻击时其主人佩戴）→ 直接生效
        Player selfWearer = attacker instanceof Player p ? p : null;
        if (selfWearer == null
                && attacker instanceof net.minecraft.world.entity.OwnableEntity ownable
                && ownable.getOwner() instanceof Player petOwner) {
            selfWearer = petOwner;
        }

        if (selfWearer != null
                && countCharmItems(selfWearer, Moditems.Gem_Magecraft.get()) > 0) {
            attacker.addEffect(new MobEffectInstance(ModEffects.RIN_CRIT_DMG, 200, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));
            addGemEnergy(selfWearer, 1);
        }

        // 5 格内队友（含宠物）佩戴 → 攻击者获得强化，佩戴者 +1
        for (Player owner : attacker.level().getEntitiesOfClass(
                Player.class, attacker.getBoundingBox().inflate(5.0))) {
            if (countCharmItems(owner, Moditems.Gem_Magecraft.get()) == 0) continue;
            if (attacker.distanceToSqr(owner) > 25.0) continue;
            if (!isAllyAttacker(owner, attacker)) continue;

            if (selfWearer != null && owner == selfWearer) continue;   // 已在上面处理过

            attacker.addEffect(new MobEffectInstance(ModEffects.RIN_CRIT_DMG, 200, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()), owner);
            addGemEnergy(owner, 1);
        }
    }

    /** 每秒刷新宝石能量与联动状态显示 */
    private void onGemTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return;
        if (player.tickCount % 20 != 0) return;
        if (countCharmItems(player, Moditems.Gem_Magecraft.get()) == 0) return;

        ensureGemEnergy(player);
        mirrorGem(player);
    }

    /** 自在远坂流：佩戴【心眼（真）】且饥饿值 > 50% 时，攻击追加 600% 范围伤害 */
    private void onGemLinkageAttack(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        if (!(event.getSource().getEntity() instanceof Player player)) return;
        if (player == event.getEntity()) return;
        if (player.level().isClientSide()) return;
        if (!(player.level() instanceof ServerLevel level)) return;
        if (!(event.getEntity() instanceof net.minecraft.world.entity.LivingEntity target)) return;

        if (countCharmItems(player, Moditems.Gem_Magecraft.get()) == 0) return;
        if (countCharmItems(player, Moditems.Minds_Eye_True.get()) == 0) return;

        // 只看饥饿值，不看饱食度：<= 10 即 50%
        if (player.getFoodData().getFoodLevel() <= 10) return;

        float attack = (float) player.getAttributeValue(
                net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE);
        float damage = attack * 6.00f;

        hurtThroughArmor(target, damage, player);

        // 目标身上：无伤害爆炸 + 大量红色粒子
        level.sendParticles(net.minecraft.core.particles.ParticleTypes.EXPLOSION_EMITTER,
                target.getX(), target.getY() + 1.0, target.getZ(), 1, 0.0, 0.0, 0.0, 0.0);
        level.sendParticles(
                new net.minecraft.core.particles.DustParticleOptions(
                        new org.joml.Vector3f(1.0f, 0.15f, 0.15f), 1.8f),
                target.getX(), target.getY() + 1.0, target.getZ(), 120, 2.0, 1.5, 2.0, 0.08);

        // 目标 5 格内其它非友方
        double cx = target.getX(), cy = target.getY(), cz = target.getZ();
        for (var other : level.getEntitiesOfClass(
                net.minecraft.world.entity.LivingEntity.class,
                new net.minecraft.world.phys.AABB(cx - 5, cy - 5, cz - 5, cx + 5, cy + 5, cz + 5))) {
            if (!other.isAlive() || other == target || other == player) continue;
            if (other.distanceToSqr(cx, cy, cz) > 25.0) continue;
            if (other instanceof Player p && getAllies(player, 5.0).contains(p)) continue;
            if (other instanceof net.minecraft.world.entity.OwnableEntity ownable
                    && ownable.getOwner() != null) continue;

            hurtThroughArmor(other, damage, player);
        }
    }
    /** C + 右键：宝石爆发 */
    public static void castGemNova(Player player) {
        if (!(player.level() instanceof ServerLevel level)) return;
        if (countCharmItems(player, Moditems.Gem_Magecraft.get()) == 0) return;

        int energy = getGemEnergy(player);
        if (energy < 15) return;

        float attack = (float) player.getAttributeValue(
                net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE);
        float damage = attack * 0.90f;

        double cx = player.getX(), cy = player.getY(), cz = player.getZ();

        java.util.List<net.minecraft.world.entity.LivingEntity> targets = new java.util.ArrayList<>();
        for (var other : level.getEntitiesOfClass(
                net.minecraft.world.entity.LivingEntity.class,
                new net.minecraft.world.phys.AABB(cx - 5, cy - 5, cz - 5, cx + 5, cy + 5, cz + 5))) {
            if (!other.isAlive() || other == player) continue;
            if (other.distanceToSqr(cx, cy, cz) > 25.0) continue;
            if (other instanceof Player p && getAllies(player, 5.0).contains(p)) continue;
            if (other instanceof net.minecraft.world.entity.OwnableEntity ownable
                    && ownable.getOwner() != null) continue;
            targets.add(other);
        }

        if (targets.isEmpty()) return;

        // 第一段：范围 90%
        for (var target : targets) {
            hurtThroughArmor(target, damage, player);
        }

        // 五彩粒子
        gemParticles(level, player, 120);

        // 每 3 点能量追加一次随机单体，最多 33 轮
        int remaining = energy;
        int rounds = 0;

        while (remaining >= 3 && rounds < 33) {
            java.util.List<net.minecraft.world.entity.LivingEntity> alive = new java.util.ArrayList<>();
            for (var target : targets) {
                if (target.isAlive()) alive.add(target);
            }
            if (alive.isEmpty()) break;

            remaining -= 3;
            rounds++;

            var picked = alive.get(player.getRandom().nextInt(alive.size()));
            hurtThroughArmor(picked, damage, player);
            gemParticles(level, picked, 20);
        }

        bumpItemInt(player, Moditems.Gem_Magecraft.get(),
                ModDataComponents.GEM_ENERGY.get(), remaining - energy, 99);
        mirrorGem(player);
    }

    /** 五颜六色粒子 */
    private static void gemParticles(ServerLevel level, net.minecraft.world.entity.Entity entity, int amount) {
        float[][] colors = {
                {1.0f, 0.3f, 0.4f}, {1.0f, 0.8f, 0.3f}, {0.4f, 1.0f, 0.5f},
                {0.4f, 0.7f, 1.0f}, {0.8f, 0.5f, 1.0f}, {1.0f, 1.0f, 1.0f}
        };

        double x = entity.getX();
        double y = entity.getY() + 1.0;
        double z = entity.getZ();

        for (var c : colors) {
            level.sendParticles(
                    new net.minecraft.core.particles.DustParticleOptions(
                            new org.joml.Vector3f(c[0], c[1], c[2]), 1.5f),
                    x, y, z, Math.max(1, amount / colors.length), 1.5, 1.2, 1.5, 0.05);
        }
    }
    // ===== Mind's Eye (True) =====

    private static boolean mindsEyeRunning = false;

    /** 5 格内队友攻击后：佩戴者对目标追加 200% 攻击力伤害并回复 10 饥饿 */
    private void onMindsEyeAllyHit(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        if (mindsEyeRunning) return;
        if (!(event.getSource().getEntity() instanceof net.minecraft.world.entity.LivingEntity attacker)) return;
        if (attacker == event.getEntity()) return;
        if (attacker.level().isClientSide()) return;
        if (!(event.getEntity() instanceof net.minecraft.world.entity.LivingEntity target)) return;
        if (target.isDeadOrDying()) return;

        for (Player owner : attacker.level().getEntitiesOfClass(
                Player.class, attacker.getBoundingBox().inflate(5.0))) {
            if (owner == attacker) continue;
            if (countCharmItems(owner, Moditems.Minds_Eye_True.get()) == 0) continue;
            if (attacker.distanceToSqr(owner) > 25.0) continue;
            if (!isAllyAttacker(owner, attacker)) continue;

            float attack = (float) owner.getAttributeValue(
                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE);

            mindsEyeRunning = true;
            try {
                hurtThroughArmor(target, attack * 2.00f, owner);
            } finally {
                mindsEyeRunning = false;
            }

            restoreFood(owner, 10);
        }
    }
    // ===== Dragon Reactor Core =====

    private static int getCoreResonance(Player player) {
        return bumpItemInt(player, Moditems.Dragon_Reactor_Core.get(),
                ModDataComponents.CORE_RESONANCE.get(), 0, 99);
    }

    private static void addCoreResonance(Player player, int delta) {
        bumpItemInt(player, Moditems.Dragon_Reactor_Core.get(),
                ModDataComponents.CORE_RESONANCE.get(), delta, 99);
        mirrorCore(player);
    }

    private static void mirrorCore(Player player) {
        int value = bumpItemInt(player, Moditems.Dragon_Reactor_Core.get(),
                ModDataComponents.CORE_RESONANCE.get(), 0, 99);

        var curiosOpt = CuriosApi.getCuriosInventory(player);
        if (curiosOpt.isEmpty()) return;
        for (var handler : curiosOpt.get().getCurios().values()) {
            var stacks = handler.getStacks();
            for (int i = 0; i < stacks.getSlots(); i++) {
                var stack = stacks.getStackInSlot(i);
                if (!stack.is(Moditems.Dragon_Reactor_Core.get())) continue;
                stack.set(ModDataComponents.CORE_RESONANCE.get(), value);
            }
        }
    }

    /** 佩戴者攻击：+1 炉心共鸣 */
    private void onDragonCoreAttack(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        if (!(event.getSource().getEntity() instanceof Player player)) return;
        if (player == event.getEntity()) return;
        if (player.level().isClientSide()) return;
        if (countCharmItems(player, Moditems.Dragon_Reactor_Core.get()) == 0) return;

        addCoreResonance(player, 1);
    }

    /** 5 格内队友攻击：佩戴者获得【saber·伤害强化】+3 共鸣 */
    private void onDragonCoreAllyHit(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        if (!(event.getSource().getEntity() instanceof net.minecraft.world.entity.LivingEntity attacker)) return;
        if (attacker == event.getEntity()) return;
        if (attacker.level().isClientSide()) return;

        for (Player owner : attacker.level().getEntitiesOfClass(
                Player.class, attacker.getBoundingBox().inflate(5.0))) {
            if (owner == attacker) continue;
            if (countCharmItems(owner, Moditems.Dragon_Reactor_Core.get()) == 0) continue;
            if (attacker.distanceToSqr(owner) > 25.0) continue;
            if (!isAllyAttacker(owner, attacker)) continue;

            owner.addEffect(new MobEffectInstance(ModEffects.SABER_DAMAGE_BOOST, 200, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()), attacker);
            addCoreResonance(owner, 3);
        }
    }

    /** C + 右键：前方扇形龙卷 */
    public static void castDragonCoreNova(Player player) {
        if (!(player.level() instanceof ServerLevel level)) return;
        if (countCharmItems(player, Moditems.Dragon_Reactor_Core.get()) == 0) return;

        int resonance = getCoreResonance(player);
        int consumed = 0;

        if (resonance > 0) {
            consumed = resonance;
            bumpItemInt(player, Moditems.Dragon_Reactor_Core.get(),
                    ModDataComponents.CORE_RESONANCE.get(), -resonance, 99);
        } else {
            addCoreResonance(player, 3);
        }

        mirrorCore(player);

        float attack = (float) player.getAttributeValue(
                net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE);
        float damage = attack * 1.50f * (1.0f + 0.14f * consumed);

        var look = player.getLookAngle();
        var origin = player.position();

        for (var other : level.getEntitiesOfClass(
                net.minecraft.world.entity.LivingEntity.class,
                player.getBoundingBox().inflate(5.5))) {
            if (!other.isAlive() || other == player) continue;

            var to = other.position().add(0, other.getBbHeight() * 0.5, 0).subtract(origin.add(0, 1.0, 0));
            double distance = to.length();
            if (distance > 5.0 || distance < 0.1) continue;

            double dot = to.normalize().dot(look);
            if (dot < Math.cos(Math.toRadians(45.0))) continue;   // 90 度扇形

            if (other instanceof Player p && getAllies(player, 5.0).contains(p)) continue;
            if (other instanceof net.minecraft.world.entity.OwnableEntity ownable
                    && ownable.getOwner() != null) continue;

            hurtThroughArmor(other, damage, player);
        }

        // 淡青色竖状龙卷粒子（前方扇形展开）
        for (int i = 0; i < 5; i++) {
            double angle = Math.toRadians(-40 + i * 20);
            var dir = new org.joml.Vector3f((float) look.x, 0.0f, (float) look.z);
            if (dir.lengthSquared() < 0.0001f) continue;
            dir.normalize();
            dir.rotateY((float) angle);

            for (int h = 0; h < 3; h++) {
                double px = player.getX() + dir.x * (1.5 + h * 1.2);
                double pz = player.getZ() + dir.z * (1.5 + h * 1.2);

                for (int y = 0; y < 8; y++) {
                    level.sendParticles(
                            new net.minecraft.core.particles.DustParticleOptions(
                                    new org.joml.Vector3f(0.65f, 0.95f, 0.95f), 1.6f),
                            px, player.getY() + 0.3 + y * 0.45, pz,
                            3, 0.15, 0.1, 0.15, 0.02);
                }
            }
        }

        level.playSound(null, player.getX(), player.getY(), player.getZ(),
                net.minecraft.sounds.SoundEvents.ENDER_DRAGON_FLAP,
                net.minecraft.sounds.SoundSource.PLAYERS, 1.2f, 1.0f);

        if (consumed > 0) {
            restoreFoodOverflow(player, consumed * 8);
        }
    }
    /** 脱下饰品后清理本应随之消失的无限时长效果 */
    private void onCurioRemovalCleanup(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return;
        if (player.tickCount % 20 != 0) return;

        // 血仇：需要【以血还血】
        if (player.hasEffect(ModEffects.VENDETTA)
                && countCharmItems(player, Moditems.Blood_For_Blood.get()) == 0) {
            player.removeEffect(ModEffects.VENDETTA);
        }

        // 变身与永续的燃烧：需要【此身为炬】
        if (countCharmItems(player, Moditems.Pyric_Corpus.get()) == 0) {
            if (player.hasEffect(ModEffects.KHASLANA)) {
                player.removeEffect(ModEffects.KHASLANA);
            }
            if (player.hasEffect(ModEffects.SOUL_BLAZE)) {
                player.removeEffect(ModEffects.SOUL_BLAZE);
            }
            if (player.hasEffect(ModEffects.ETERNAL_BURNING)) {
                player.removeEffect(ModEffects.ETERNAL_BURNING);
            }
        } else if (player.hasEffect(ModEffects.ETERNAL_BURNING)
                && !player.hasEffect(ModEffects.KHASLANA)) {
            // 已解除变身 → 永续的燃烧也随之结束
            player.removeEffect(ModEffects.ETERNAL_BURNING);
        }

        // 军功/爵位：佩戴者取下【荣光属于凯撒】后，被指定者不再保有
        if (countCharmItems(player, Moditems.Ave_Imperator.get()) == 0
                && player.getPersistentData().hasUUID("imperator_target")) {

            java.util.UUID targetId = player.getPersistentData().getUUID("imperator_target");
            player.getPersistentData().remove("imperator_target");

            if (player.level() instanceof ServerLevel serverLevel) {
                var target = serverLevel.getEntity(targetId);
                if (target instanceof net.minecraft.world.entity.LivingEntity livingTarget) {
                    livingTarget.removeEffect(ModEffects.PEERAGE);
                    livingTarget.removeEffect(ModEffects.MILITARY_MERIT);
                }
            }
        }

        // 同袍：佩戴者取下【生生之德，品物流形】后，同袍失效
        if (countCharmItems(player, Moditems.Of_Virtue_Forms_Unfold.get()) == 0
                && player.getPersistentData().hasUUID("comrade_target")) {

            java.util.UUID targetId = player.getPersistentData().getUUID("comrade_target");
            player.getPersistentData().remove("comrade_target");

            if (player.level() instanceof ServerLevel serverLevel) {
                var target = serverLevel.getEntity(targetId);
                if (target instanceof net.minecraft.world.entity.LivingEntity livingTarget) {
                    livingTarget.removeEffect(ModEffects.COMRADE);
                }
            }
        }

        // 遗世冥域 / 死龙：需要【掌心淌过的荒芜】
        if (countCharmItems(player, Moditems.Desolation_Across_Palms.get()) == 0) {
            if (player.hasEffect(ModEffects.LOST_NETHERLAND)) {
                player.removeEffect(ModEffects.LOST_NETHERLAND);
            }
            if (player.getPersistentData().getFloat("desolation_dragon_hp") > 0.0f) {
                player.getPersistentData().putFloat("desolation_dragon_hp", 0.0f);
                player.getPersistentData().putFloat("desolation_dragon_max", 0.0f);
                mirrorDragon(player);
            }
        }
    }
    /** 诡计之诗：老主顾及其周边护甲降低 */
    private void onHeartsTrickeryArmor(net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent event) {
        if (!(event.getSource().getEntity() instanceof Player attacker)) return;
        if (attacker.level().isClientSide()) return;
        if (!hasLinkage(attacker, 7)) return;

        var victim = event.getEntity();
        float pen = 0.0f;

        if (victim.hasEffect(ModEffects.REGULAR_CUSTOMER)) {
            pen = 0.20f;
        } else {
            for (var other : victim.level().getEntitiesOfClass(
                    net.minecraft.world.entity.LivingEntity.class,
                    victim.getBoundingBox().inflate(5.0))) {
                if (!other.isAlive()) continue;
                if (other == victim) continue;
                if (other.distanceToSqr(victim) > 25.0) continue;
                if (!other.hasEffect(ModEffects.REGULAR_CUSTOMER)) continue;
                pen = 0.12f;
                break;
            }
        }

        if (pen <= 0.0f) return;

        applyTrickeryArmor(victim, pen, 40L);
    }

    /** 天空之诗：提供的治疗量 +72% */
    private void onHeartsSkyHealing(net.neoforged.neoforge.event.entity.living.LivingHealEvent event) {
        var healed = event.getEntity();
        if (healed.level().isClientSide()) return;
        if (event.getAmount() <= 0.0f) return;

        for (Player owner : healed.level().getEntitiesOfClass(
                Player.class, healed.getBoundingBox().inflate(5.0))) {
            if (owner.distanceToSqr(healed) > 25.0) continue;
            if (!hasLinkage(owner, 6)) continue;

            // 只作用于"你提供给自己或 5 格内队友"的治疗
            if (!(healed instanceof Player healedPlayer)) continue;
            if (healedPlayer != owner && !getAllies(owner, 5.0).contains(healedPlayer)) continue;

            event.setAmount(event.getAmount() * 1.72f);
            return;
        }
    }

    /** 卡厄斯兰那免疫 debuff */
    private void onPyricDebuffImmune(net.neoforged.neoforge.event.entity.living.MobEffectEvent.Applicable event) {
        var entity = event.getEntity();
        if (entity.level().isClientSide()) return;
        if (!entity.hasEffect(ModEffects.KHASLANA)) return;
        if (event.getEffectInstance().getEffect().value().getCategory()
                != net.minecraft.world.effect.MobEffectCategory.HARMFUL) return;

        event.setResult(net.neoforged.neoforge.event.entity.living.MobEffectEvent.Applicable.Result.DO_NOT_APPLY);
    }

    // ===== 简易延迟调度（TickTask 的 tick 参数不可靠，改用自维护队列） =====

    private record PendingAction(ServerLevel level, long dueTick, Runnable action) {}

    private static final java.util.List<PendingAction> PENDING_ACTIONS = new java.util.ArrayList<>();

    /** 延后 delayTicks 执行（服务端真延迟） */
    public static void later(ServerLevel level, int delayTicks, Runnable action) {
        PENDING_ACTIONS.add(new PendingAction(level, level.getGameTime() + delayTicks, action));
    }

    private void onScheduledActionsTick(net.neoforged.neoforge.event.tick.ServerTickEvent.Post event) {
        if (PENDING_ACTIONS.isEmpty()) return;

        // 先摘出所有到期任务并移出队列，再统一执行
        // （任务内部可能再次调用 later()，边遍历边执行会触发 ConcurrentModificationException）
        java.util.List<PendingAction> due = new java.util.ArrayList<>();

        var iterator = PENDING_ACTIONS.iterator();
        while (iterator.hasNext()) {
            var pending = iterator.next();
            if (pending.level().getGameTime() < pending.dueTick()) continue;

            iterator.remove();
            due.add(pending);
        }

        for (var pending : due) {
            try {
                pending.action().run();
            } catch (Exception e) {
                LOGGER.error("延迟任务执行失败", e);
            }
        }
    }

    // ===== Almighty Companion (Mem) =====

    private static float getMemHp(Player player) {
        return player.getPersistentData().getFloat("mem_hp");
    }

    private static float getMemMax(Player player) {
        return player.getPersistentData().getFloat("mem_max");
    }

    private static void setMemHp(Player player, float hp) {
        player.getPersistentData().putFloat("mem_hp", Math.max(0.0f, hp));
        mirrorMem(player);
    }

    private static int getMemCharge(Player player) {
        return bumpItemInt(player, Moditems.Almighty_Companion.get(),
                ModDataComponents.MEM_CHARGE.get(), 0, 100);
    }

    private static void addMemCharge(Player player, int delta) {
        bumpItemInt(player, Moditems.Almighty_Companion.get(),
                ModDataComponents.MEM_CHARGE.get(), delta, 100);
        mirrorMem(player);
    }

    private static void mirrorMem(Player player) {
        var data = player.getPersistentData();
        float hp = data.getFloat("mem_hp");
        float max = data.getFloat("mem_max");
        int charge = bumpItemInt(player, Moditems.Almighty_Companion.get(),
                ModDataComponents.MEM_CHARGE.get(), 0, 100);

        var curiosOpt = CuriosApi.getCuriosInventory(player);
        if (curiosOpt.isEmpty()) return;
        var handlerOpt = curiosOpt.get().getStacksHandler("charm");
        if (handlerOpt.isEmpty()) return;

        var stacks = handlerOpt.get().getStacks();
        for (int i = 0; i < stacks.getSlots(); i++) {
            var stack = stacks.getStackInSlot(i);
            if (!stack.is(Moditems.Almighty_Companion.get())) continue;
            stack.set(ModDataComponents.MEM_HP.get(), hp);
            stack.set(ModDataComponents.MEM_MAX.get(), max);
            stack.set(ModDataComponents.MEM_CHARGE.get(), charge);
        }
    }

    private static void memParticles(ServerLevel level, double x, double y, double z, int amount) {
        level.sendParticles(
                new net.minecraft.core.particles.DustParticleOptions(
                        new org.joml.Vector3f(1.0f, 0.55f, 0.75f), 1.5f),
                x, y, z, amount, 0.8, 1.0, 0.8, 0.05);
        level.sendParticles(
                new net.minecraft.core.particles.DustParticleOptions(
                        new org.joml.Vector3f(1.0f, 0.80f, 0.90f), 1.5f),
                x, y, z, amount / 2, 0.8, 1.0, 0.8, 0.05);
    }

    private static void summonMem(Player player, ServerLevel level) {
        float max = (float) (player.getMaxHealth() * 0.80 + 64.0);
        player.getPersistentData().putFloat("mem_max", max);
        setMemHp(player, max);

        memParticles(level, player.getX(), player.getY() + 1.0, player.getZ(), 70);
        level.playSound(null, player.getX(), player.getY(), player.getZ(),
                net.minecraft.sounds.SoundEvents.CAT_AMBIENT,
                net.minecraft.sounds.SoundSource.PLAYERS, 1.2f, 1.1f);
    }

    /** Attack: summon/heal Mem, and every 4th attack let Mem assist. */
    private void onMemAttack(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        var source = event.getSource();
        if (!(source.getEntity() instanceof Player player)) return;
        if (source.getEntity() == event.getEntity()) return;
        if (player.level().isClientSide()) return;
        if (!(player.level() instanceof ServerLevel level)) return;
        if (countCharmItems(player, Moditems.Almighty_Companion.get()) == 0) return;

        if (getMemHp(player) <= 0.0f) {
            summonMem(player, level);
        } else {
            float max = getMemMax(player);
            setMemHp(player, Math.min(max, getMemHp(player) + max * 0.60f));
            addMemCharge(player, 10);
        }

        var data = player.getPersistentData();
        int attacks = data.getInt("mem_attacks") + 1;
        data.putInt("mem_attacks", attacks);

        if (attacks % 4 == 0) {
            memAssist(player, level);
        }
    }

    private static void memAssist(Player player, ServerLevel level) {
        float attack = (float) player.getAttributeValue(
                net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE);

        double cx = player.getX(), cy = player.getY(), cz = player.getZ();
        memParticles(level, cx, cy + 1.0, cz, 50);

        for (int hit = 0; hit < 4; hit++) {
            for (var other : level.getEntitiesOfClass(
                    net.minecraft.world.entity.LivingEntity.class,
                    new net.minecraft.world.phys.AABB(cx - 5, cy - 5, cz - 5, cx + 5, cy + 5, cz + 5))) {
                if (!other.isAlive() || other == player) continue;
                if (other.distanceToSqr(cx, cy, cz) > 25.0) continue;
                if (other instanceof Player p && getAllies(player, 5.0).contains(p)) continue;
                if (other instanceof net.minecraft.world.entity.OwnableEntity ownable
                        && ownable.getOwner() != null) continue;

                hurtThroughArmor(other, attack * 0.36f, player);
            }
        }

        // 创世之诗：迷迷辅助时额外 60% 上限范围伤害
        if (hasLinkage(player, 0)) {
            float bonusAoe = player.getMaxHealth() * 0.60f;

            for (var other : level.getEntitiesOfClass(
                    net.minecraft.world.entity.LivingEntity.class,
                    new net.minecraft.world.phys.AABB(cx - 5, cy - 5, cz - 5, cx + 5, cy + 5, cz + 5))) {
                if (!other.isAlive() || other == player) continue;
                if (other.distanceToSqr(cx, cy, cz) > 25.0) continue;
                if (other instanceof Player p && getAllies(player, 5.0).contains(p)) continue;
                if (other instanceof net.minecraft.world.entity.OwnableEntity ownable
                        && ownable.getOwner() != null) continue;

                hurtThroughArmor(other, bonusAoe, player);
                heartsParticles(level, other, 25);
            }
        }

        // Final 90% hit (target included)
        for (var other : level.getEntitiesOfClass(
                net.minecraft.world.entity.LivingEntity.class,
                new net.minecraft.world.phys.AABB(cx - 5, cy - 5, cz - 5, cx + 5, cy + 5, cz + 5))) {
            if (!other.isAlive() || other == player) continue;
            if (other.distanceToSqr(cx, cy, cz) > 25.0) continue;
            if (other instanceof Player p && getAllies(player, 5.0).contains(p)) continue;
            if (other instanceof net.minecraft.world.entity.OwnableEntity ownable
                    && ownable.getOwner() != null) continue;

            hurtThroughArmor(other, attack * 0.90f, player);
        }
    }

    /** Aura: crit damage bonus for wearer and allies while Mem is present. */
    private void onMemTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return;
        if (player.tickCount % 20 != 0) return;
        if (countCharmItems(player, Moditems.Almighty_Companion.get()) == 0) return;

        mirrorMem(player);

        if (getMemHp(player) <= 0.0f) return;

        float ownerCrit = getCritDamageMultiplier(player, 1.0f);
        float bonus = 0.24f + 0.12f * ownerCrit;

        player.getPersistentData().putFloat("mem_crit_bonus", bonus);
        player.addEffect(new MobEffectInstance(ModEffects.MEM_CRIT_DMG, 40, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));

        for (var ally : getAllies(player, 5.0)) {
            if (ally == player) continue;
            if (ally.distanceToSqr(player) > 25.0) continue;

            ally.getPersistentData().putFloat("mem_crit_bonus", bonus);
            ally.addEffect(new MobEffectInstance(ModEffects.MEM_CRIT_DMG, 40, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()), player);
        }
    }

    /** Hunger restored: every 10 points gives Mem +1% charge. */
    /** 恢复饥饿/饱食，溢出部分转化为等额瞬间治疗 */
    private static void restoreFoodOverflow(Player player, int amount) {
        if (amount <= 0) return;

        var food = player.getFoodData();

        int foodGain = Math.min(amount, 20 - food.getFoodLevel());
        int satGain = Math.min(amount, (int) Math.floor(20.0f - food.getSaturationLevel()));

        food.setFoodLevel(food.getFoodLevel() + foodGain);
        food.setSaturation(food.getSaturationLevel() + satGain);

        int overflow = (amount - foodGain) + (amount - satGain);
        if (overflow > 0) {
            player.heal(overflow);
        }
    }
    private static void accumulateMemHunger(Player player, int amount) {
        if (amount <= 0) return;
        if (player.level().isClientSide()) return;

        java.util.List<Player> wearers = new java.util.ArrayList<>();

        if (countCharmItems(player, Moditems.Almighty_Companion.get()) > 0) {
            wearers.add(player);
        }
        for (var ally : getAllies(player, 5.0)) {
            if (!(ally instanceof Player allyPlayer)) continue;
            if (allyPlayer == player) continue;
            if (allyPlayer.distanceToSqr(player) > 25.0) continue;
            if (countCharmItems(allyPlayer, Moditems.Almighty_Companion.get()) > 0) {
                wearers.add(allyPlayer);
            }
        }

        for (var wearer : wearers) {
            var data = wearer.getPersistentData();
            float acc = data.getFloat("mem_hunger_acc") + amount;

            while (acc >= 10.0f) {
                acc -= 10.0f;
                addMemCharge(wearer, 1);
            }
            data.putFloat("mem_hunger_acc", acc);
        }
    }

    /** Vanilla food consumption also counts toward Mem charge. */
    private void onFoodEaten(net.neoforged.neoforge.event.entity.living.LivingEntityUseItemEvent.Finish event) {
        if (!(event.getEntity() instanceof Player player)) return;
        if (player.level().isClientSide()) return;

        var stack = event.getItem();
        var food = stack.get(net.minecraft.core.component.DataComponents.FOOD);
        if (food == null) return;

        int amount = food.nutrition() + Math.round(food.saturation());
        if (amount <= 0) return;

        // Red Herring: +2 extra hunger/saturation, also applies to vanilla food
        if (countCharmItems(player, Moditems.Red_Herring.get()) > 0) {
            amount += 2;

            var foodData = player.getFoodData();
            foodData.setFoodLevel(Math.min(foodData.getFoodLevel() + 2, 20));
            foodData.setSaturation(Math.min(foodData.getSaturationLevel() + 2.0F, 20.0F));
        }

        accumulateMemHunger(player, amount);
    }
    /** C + right-click on a target at 100% charge: grant Mem's Support. */
    public static void castMemSupport(Player player, int entityId) {
        if (!(player.level() instanceof ServerLevel level)) return;
        if (countCharmItems(player, Moditems.Almighty_Companion.get()) == 0) return;
        if (getMemCharge(player) < 100) return;

        var entity = level.getEntity(entityId);
        if (!(entity instanceof net.minecraft.world.entity.LivingEntity target)) return;

        bumpItemInt(player, Moditems.Almighty_Companion.get(),
                ModDataComponents.MEM_CHARGE.get(), -100, 100);
        mirrorMem(player);

        target.addEffect(new MobEffectInstance(ModEffects.MEM_SUPPORT, 300, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()), player);

        memParticles(level, target.getX(), target.getY() + target.getBbHeight() * 0.5, target.getZ(), 80);
        level.playSound(null, target.getX(), target.getY(), target.getZ(),
                net.minecraft.sounds.SoundEvents.EXPERIENCE_ORB_PICKUP,
                net.minecraft.sounds.SoundSource.PLAYERS, 1.2f, 1.0f);
    }

    /** Mem's Support: each damage dealt also deals 28% of it as true damage. */
    private void onMemSupportDamage(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        if (!(event.getSource().getEntity() instanceof Player player)) return;
        if (player.level().isClientSide()) return;
        if (!(event.getEntity() instanceof net.minecraft.world.entity.LivingEntity target)) return;
        if (!player.hasEffect(ModEffects.MEM_SUPPORT)) return;
        if (target.isDeadOrDying()) return;

        float extra = event.getNewDamage() * 0.28f;
        if (extra <= 0.0f) return;

        dealTrueDamage(target, extra, player);
    }
    // ===== Hearts Gather as One =====

    private static int heartsFlags(Player player) {
        int flags = 0;
        if (countCharmItems(player, Moditems.Almighty_Companion.get()) > 0) flags |= 1 << 0;  // 创世
        if (countCharmItems(player, Moditems.Sword_Dance_Of_The_Golden_Rose.get()) > 0) flags |= 1 << 1; // 浪漫
        if (countCharmItems(player, Moditems.Busy_As_Tribbie.get()) > 0) flags |= 1 << 2;     // 门径
        if (countCharmItems(player, Moditems.Blood_For_Blood.get()) > 0) flags |= 1 << 3;     // 纷争
        if (countCharmItems(player, Moditems.Desolation_Across_Palms.get()) > 0) flags |= 1 << 4; // 生死
        if (countCharmItems(player, Moditems.Tetrad_Wisdom_Reigns_Thrice.get()) > 0) flags |= 1 << 5; // 理性
        if (countCharmItems(player, Moditems.First_Light_Heals_The_World.get()) > 0) flags |= 1 << 6; // 天空
        if (countCharmItems(player, Moditems.The_Hospitable_Dolosian.get()) > 0) flags |= 1 << 7;     // 诡计
        if (countCharmItems(player, Moditems.Pyric_Corpus.get()) > 0) flags |= 1 << 8;        // 负世
        if (countCharmItems(player, Moditems.The_Sirens_Sing.get()) > 0) flags |= 1 << 9;     // 海洋
        if (countCharmItems(player, Moditems.Ave_Imperator.get()) > 0) flags |= 1 << 10;      // 律法
        if (countCharmItems(player, Moditems.With_Me_This_Night.get()) > 0) flags |= 1 << 11; // 岁月
        if (countCharmItems(player, Moditems.Of_Virtue_Forms_Unfold.get()) > 0) flags |= 1 << 12; // 大地
        flags |= 1 << 13;                                                                      // 真我（自身，恒激活）
        return flags;
    }

    private static int getHeartsMemory(Player player) {
        return bumpItemInt(player, Moditems.Hearts_Gather_As_One.get(),
                ModDataComponents.HEARTS_MEMORY.get(), 0, 27);
    }

    private static void addHeartsMemory(Player player, int delta) {
        bumpItemInt(player, Moditems.Hearts_Gather_As_One.get(),
                ModDataComponents.HEARTS_MEMORY.get(), delta, 27);
        mirrorHearts(player);
    }

    private static float getDemiurgeMax(Player player) {
        return player.getPersistentData().getFloat("demiurge_max");
    }

    private static float getDemiurgeHp(Player player) {
        return player.getPersistentData().getFloat("demiurge_hp");
    }

    private static void mirrorHearts(Player player) {
        int memory = bumpItemInt(player, Moditems.Hearts_Gather_As_One.get(),
                ModDataComponents.HEARTS_MEMORY.get(), 0, 27);
        float hp = player.getPersistentData().getFloat("demiurge_hp");
        float max = player.getPersistentData().getFloat("demiurge_max");
        int flags = heartsFlags(player);

        var curiosOpt = CuriosApi.getCuriosInventory(player);
        if (curiosOpt.isEmpty()) return;
        for (var handler : curiosOpt.get().getCurios().values()) {
            var stacks = handler.getStacks();
            for (int i = 0; i < stacks.getSlots(); i++) {
                var stack = stacks.getStackInSlot(i);
                if (!stack.is(Moditems.Hearts_Gather_As_One.get())) continue;
                stack.set(ModDataComponents.HEARTS_MEMORY.get(), memory);
                stack.set(ModDataComponents.DEMIURGE_HP.get(), hp);
                stack.set(ModDataComponents.DEMIURGE_MAX.get(), max);
                stack.set(ModDataComponents.LINKAGE_FLAGS.get(), flags);
            }
        }
    }

    private static boolean hasDemiurge(Player player) {
        return getDemiurgeHp(player) > 0.0f;
    }

    /** 攻击：追忆 + 德谬歌追加伤害 */
    private void onHeartsAttack(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        var source = event.getSource();
        if (!(source.getEntity() instanceof Player player)) return;
        if (source.getEntity() == event.getEntity()) return;
        if (!(event.getEntity() instanceof net.minecraft.world.entity.LivingEntity target)) return;
        if (player.level().isClientSide()) return;
        if (!(player.level() instanceof ServerLevel level)) return;
        if (countCharmItems(player, Moditems.Hearts_Gather_As_One.get()) == 0) return;

        addHeartsMemory(player, 4);

        if (hasDemiurge(player)) {
            addHeartsMemory(player, 3);

            float maxHp = player.getMaxHealth();
            hurtThroughArmor(target, maxHp * 0.30f, player);
            heartsParticles(level, target, 30);

            double cx = target.getX(), cy = target.getY(), cz = target.getZ();
            for (var other : level.getEntitiesOfClass(
                    net.minecraft.world.entity.LivingEntity.class,
                    new net.minecraft.world.phys.AABB(cx - 5, cy - 5, cz - 5, cx + 5, cy + 5, cz + 5))) {
                if (!other.isAlive() || other == player) continue;
                if (other.distanceToSqr(cx, cy, cz) > 25.0) continue;
                if (other instanceof Player p && getAllies(player, 5.0).contains(p)) continue;
                if (other instanceof net.minecraft.world.entity.OwnableEntity ownable
                        && ownable.getOwner() != null) continue;

                hurtThroughArmor(other, maxHp * 0.30f, player);
                heartsParticles(level, other, 20);
            }
        }

        if (getHeartsMemory(player) >= 24) {
            for (var inst : new java.util.ArrayList<>(player.getActiveEffects())) {
                if (inst.getEffect().value().getCategory()
                        == net.minecraft.world.effect.MobEffectCategory.HARMFUL) {
                    player.removeEffect(inst.getEffect());
                }
            }
        }
    }

    private static void heartsParticles(ServerLevel level, net.minecraft.world.entity.LivingEntity target, int amount) {
        double x = target.getX();
        double y = target.getY() + target.getBbHeight() * 0.5;
        double z = target.getZ();

        level.sendParticles(new net.minecraft.core.particles.DustParticleOptions(
                new org.joml.Vector3f(1.0f, 0.55f, 0.75f), 1.5f), x, y, z, amount, 0.6, 0.8, 0.6, 0.05);
        level.sendParticles(new net.minecraft.core.particles.DustParticleOptions(
                new org.joml.Vector3f(1.0f, 0.80f, 0.90f), 1.5f), x, y, z, amount / 2, 0.6, 0.8, 0.6, 0.05);
    }

    /** 光环 + 德谬歌生命同步 */
    private void onHeartsTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) return;
        if (player.tickCount % 10 != 0) return;
        if (countCharmItems(player, Moditems.Hearts_Gather_As_One.get()) == 0) return;

        mirrorHearts(player);

        // Demiurge present -> +24% max HP
        var healthAttr = player.getAttribute(
                net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH);
        if (healthAttr != null) {
            var healthId = net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(
                    MOD_ID, "hearts_demiurge_health");
            if (hasDemiurge(player)) {
                healthAttr.addOrUpdateTransientModifier(new net.minecraft.world.entity.ai.attributes.AttributeModifier(
                        healthId, 0.24, net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL));
            } else {
                healthAttr.removeModifier(healthId);
            }
        }

        // 德谬歌生命百分比跟随佩戴者
        if (hasDemiurge(player)) {
            float pct = player.getMaxHealth() > 0.0f
                    ? player.getHealth() / player.getMaxHealth() : 0.0f;
            player.getPersistentData().putFloat("demiurge_hp", getDemiurgeMax(player) * pct);
        }

        if (player.tickCount % 20 != 0) return;

        // 伤害强化：佩戴者 + 5 格内队友
        // 纷争：未处于血仇时移速 +100%
        var speedAttr = player.getAttribute(
                net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED);
        if (speedAttr != null) {
            var speedId = net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(
                    MOD_ID, "hearts_strife_speed");
            if (hasLinkage(player, 3) && !player.hasEffect(ModEffects.VENDETTA)) {
                speedAttr.addOrUpdateTransientModifier(new net.minecraft.world.entity.ai.attributes.AttributeModifier(
                        speedId, 1.0, net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL));
            } else {
                speedAttr.removeModifier(speedId);
            }
        }

        // 负世：火种不低于 6
        if (hasLinkage(player, 8)) {
            int embersNow = getEmbers(player);
            if (embersNow < 6) {
                bumpItemInt(player, Moditems.Pyric_Corpus.get(),
                        ModDataComponents.PYRIC_EMBERS.get(), 6 - embersNow, 15);
            }
        }

        player.addEffect(new MobEffectInstance(ModEffects.CYRENE_BOOST, 40, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));

        boolean needDomain = player.getEffect(ModEffects.CYRENE_DOMAIN) == null
                || player.getEffect(ModEffects.CYRENE_DOMAIN).getDuration() <= 60;
        if (needDomain) {
            player.addEffect(new MobEffectInstance(ModEffects.CYRENE_DOMAIN, 200, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));
        }

        for (var ally : getAllies(player, 5.0)) {
            if (ally == player) continue;
            if (ally.distanceToSqr(player) > 25.0) continue;

            ally.addEffect(new MobEffectInstance(ModEffects.CYRENE_BOOST, 40, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()), player);

            var domain = ally.getEffect(ModEffects.CYRENE_DOMAIN);
            if (domain == null || domain.getDuration() <= 60) {
                ally.addEffect(new MobEffectInstance(ModEffects.CYRENE_DOMAIN, 200, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()), player);
            }
        }
    }

    /** C + 右键：召唤德谬歌 */
    public static void castHeartsDemiurge(Player player) {
        if (!(player.level() instanceof ServerLevel level)) return;
        if (countCharmItems(player, Moditems.Hearts_Gather_As_One.get()) == 0) return;
        if (getHeartsMemory(player) < 24) return;

        bumpItemInt(player, Moditems.Hearts_Gather_As_One.get(),
                ModDataComponents.HEARTS_MEMORY.get(), -24, 27);

        float maxHp = player.getMaxHealth();
        player.getPersistentData().putFloat("demiurge_max", maxHp);
        player.getPersistentData().putFloat("demiurge_hp", maxHp);

        // 粒子 + 音效
        level.sendParticles(new net.minecraft.core.particles.DustParticleOptions(
                new org.joml.Vector3f(1.0f, 0.55f, 0.75f), 1.6f),
                player.getX(), player.getY() + 1.0, player.getZ(), 90, 1.5, 1.2, 1.5, 0.05);
        level.sendParticles(new net.minecraft.core.particles.DustParticleOptions(
                new org.joml.Vector3f(0.7f, 1.0f, 0.95f), 1.6f),
                player.getX(), player.getY() + 1.0, player.getZ(), 70, 1.5, 1.2, 1.5, 0.05);
        level.playSound(null, player.getX(), player.getY(), player.getZ(),
                net.minecraft.sounds.SoundEvents.EXPERIENCE_ORB_PICKUP,
                net.minecraft.sounds.SoundSource.PLAYERS, 1.2f, 1.0f);

        // 回满饥饿 + 献予一切生命
        restoreFood(player, 20);
        player.addEffect(new MobEffectInstance(ModEffects.THIS_ODE, 200, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));

        for (var ally : getAllies(player, 5.0)) {
            if (ally == player) continue;
            if (ally.distanceToSqr(player) > 25.0) continue;

            if (ally instanceof Player allyPlayer) {
                restoreFood(allyPlayer, 20);
            }
            ally.addEffect(new MobEffectInstance(ModEffects.THIS_ODE, 200, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()), player);
        }

        // 真我之诗：召唤范围伤害 + 额外随机目标
        float aoe = maxHp * 0.60f;
        double cx = player.getX(), cy = player.getY(), cz = player.getZ();

        java.util.List<net.minecraft.world.entity.LivingEntity> targets = new java.util.ArrayList<>();
        for (var other : level.getEntitiesOfClass(
                net.minecraft.world.entity.LivingEntity.class,
                new net.minecraft.world.phys.AABB(cx - 5, cy - 5, cz - 5, cx + 5, cy + 5, cz + 5))) {
            if (!other.isAlive() || other == player) continue;
            if (other.distanceToSqr(cx, cy, cz) > 25.0) continue;
            if (other instanceof Player p && getAllies(player, 5.0).contains(p)) continue;
            if (other instanceof net.minecraft.world.entity.OwnableEntity ownable
                    && ownable.getOwner() != null) continue;

            hurtThroughArmor(other, aoe, player);
            heartsParticles(level, other, 25);
            targets.add(other);
        }

        if (!targets.isEmpty()) {
            var extra = targets.get(player.getRandom().nextInt(targets.size()));
            hurtThroughArmor(extra, aoe, player);
        }

        mirrorHearts(player);
    }

    /** 伤害加成：昔涟强化 / 献予一切生命 / 联动诗篇 */
    private void onHeartsDamageBoost(net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent event) {
        if (!(event.getSource().getEntity() instanceof net.minecraft.world.entity.LivingEntity attacker)) return;
        if (attacker.level().isClientSide()) return;
        boolean heartsWearer = attacker instanceof Player heartsPlayer
                && countCharmItems(heartsPlayer, Moditems.Hearts_Gather_As_One.get()) > 0;
        if (!heartsWearer) {
            // 【同袍】攻击：只享受大地之诗 +24%
            if (attacker.hasEffect(ModEffects.COMRADE)
                    && comradeOwnerHasLinkage(attacker, 12)) {
                event.setAmount(event.getAmount() * 1.24f);
            }
            return;
        }
        if (attacker == event.getEntity()) return;
        // 走到这里说明佩戴众愿 → attacker 必为玩家
        Player heartsAttacker = (Player) attacker;


        float mult = 1.0f;

        int flags = heartsFlags(heartsAttacker);
        if ((flags & (1 << 1)) != 0) mult *= 1.72f;   // 浪漫
        if ((flags & (1 << 0)) != 0) {                // 创世：+16% 上限作为攻击力
            event.setAmount(event.getAmount() + attacker.getMaxHealth() * 0.16f);
        }
        if ((flags & (1 << 4)) != 0 && hasDragon(heartsAttacker)) {   // 生死：召唤死龙时按快照结算
            float perBud = attacker.getPersistentData().getFloat("hearts_bud_rate");
            if (perBud <= 0.0f) perBud = 0.0024f;

            int snapshot = attacker.getPersistentData().getInt("hearts_bud_snapshot");
            if (snapshot <= 0) snapshot = (int) getNewBud(heartsAttacker);

            mult *= 1.0f + perBud * snapshot;
        }
        if (attacker.hasEffect(ModEffects.TRUTH)) {
            mult *= 1.40f;                            // 真知 +40%
        }
        if ((flags & (1 << 7)) != 0) mult *= 1.36f;   // 诡计
        if ((flags & (1 << 9)) != 0) mult *= 2.20f;   // 海洋
        if ((flags & (1 << 11)) != 0) mult *= 1.18f;  // 岁月

        if (mult != 1.0f) {
            float before = event.getAmount();
            event.setAmount(before * mult);

        }
    }

    /** 昔涟·伤害强化 / 献予一切生命 / 真知：对所有持有效果的玩家生效（含队友） */
    /** 计算攻击者的"造成的伤害提高"倍率（供普通攻击与技能伤害共用） */
    public static float buffDamageMultiplier(net.minecraft.world.entity.LivingEntity attacker) {
        if (attacker == null || attacker.level().isClientSide()) return 1.0f;

        float mult = 1.0f;

        if (attacker.hasEffect(ModEffects.CYRENE_BOOST)) mult *= 1.20f;
        if (attacker.hasEffect(ModEffects.THIS_ODE)) mult *= 1.40f;
        if (attacker.hasEffect(ModEffects.TRUTH)) mult *= 1.40f;
        if (attacker.hasEffect(ModEffects.SABER_DAMAGE_BOOST)) mult *= 1.60f;
        if (attacker.hasEffect(ModEffects.KING_BURDEN)) mult *= 1.20f;
        if (attacker.hasEffect(ModEffects.NAVIGATORS_SEMAPHORE)) mult *= 1.20f;
        if (attacker.hasEffect(ModEffects.PROTOCOL_VERDICT)) mult *= 3.00f;

        if (attacker.hasEffect(ModEffects.CERTIFIED_BANGER)
                && attacker instanceof Player antePlayer
                && countCharmItems(antePlayer, Moditems.Ante_Up_The_Abyss.get()) > 0) {
            mult *= 2.12f;
        }

        if (attacker.hasEffect(ModEffects.FEVER)) {
            int atmo = attacker instanceof Player feverPlayer ? getAtmosphere(feverPlayer) : 0;
            mult *= 1.0f + 0.60f + atmo * 0.02f;
        }

        return mult;
    }

    private void onCyreneBuffDamage(net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent event) {
        if (!(event.getSource().getEntity() instanceof net.minecraft.world.entity.LivingEntity attacker)) return;
        if (attacker.level().isClientSide()) return;
        if (attacker == event.getEntity()) return;

        float mult = buffDamageMultiplier(attacker);
        if (mult == 1.0f) return;

        event.setAmount(event.getAmount() * mult);
    }
    /** 昔涟·结界：每次造成伤害追加 24% 真实伤害 */
    private void onCyreneDomainDamage(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        if (!(event.getSource().getEntity() instanceof net.minecraft.world.entity.LivingEntity attacker)) return;
        if (attacker.level().isClientSide()) return;
        if (!(event.getEntity() instanceof net.minecraft.world.entity.LivingEntity target)) return;
        if (!attacker.hasEffect(ModEffects.CYRENE_DOMAIN)) return;
        if (target.isDeadOrDying()) return;

        float extra = event.getNewDamage() * 0.24f;
        if (extra <= 0.0f) return;

        dealTrueDamage(target, extra, attacker instanceof Player p ? p : null);
    }

    /** 联动诗篇：护甲穿透 / 攻击回饥饿 */
    private void onHeartsLinkageSupport(net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent event) {
        if (event.getSource().is(net.minecraft.tags.DamageTypeTags.BYPASSES_ARMOR)) return;   // 真实伤害不需要穿透补偿
        if (!(event.getSource().getEntity() instanceof Player attacker)) return;
        if (attacker.level().isClientSide()) return;
        if (countCharmItems(attacker, Moditems.Hearts_Gather_As_One.get()) == 0) return;

        int flags = heartsFlags(attacker);
        float pen = 0.0f;
        if ((flags & (1 << 1)) != 0) pen += 0.36f;   // 浪漫
        if ((flags & (1 << 2)) != 0) pen += 0.12f;   // 门径

        if (pen > 0.0f) {
            var target = event.getEntity();
            float fullArmor = (float) target.getAttributeValue(
                    net.minecraft.world.entity.ai.attributes.Attributes.ARMOR);
            if (fullArmor > 0.0f) {
                float toughness = (float) target.getAttributeValue(
                        net.minecraft.world.entity.ai.attributes.Attributes.ARMOR_TOUGHNESS);
                float afterArmor = net.minecraft.world.damagesource.CombatRules.getDamageAfterAbsorb(
                        target, event.getAmount(), event.getSource(), fullArmor * (1.0f - Math.min(pen, 0.9f)), toughness);
                float needed = solveOriginalDamage(target, event.getSource(), afterArmor, fullArmor, toughness);
                event.setAmount(Math.max(needed, 0.0f));
            }
        }
    }

    /** 同袍的指定者是否佩戴着某条联动 */
    private static boolean comradeOwnerHasLinkage(net.minecraft.world.entity.LivingEntity comrade, int bit) {
        if (!(comrade.level() instanceof ServerLevel level)) return false;

        var data = comrade.getPersistentData();
        if (!data.hasUUID("comrade_owner")) return false;

        Player owner = level.getPlayerByUUID(data.getUUID("comrade_owner"));
        return owner != null && hasLinkage(owner, bit);
    }
    /** 附近 32 格内是否有佩戴「律法」联动的玩家 */
    private static boolean hasNearbyImperatorLinkage(Player player) {
        for (Player nearby : player.level().getEntitiesOfClass(
                Player.class, player.getBoundingBox().inflate(32.0))) {
            if (hasLinkage(nearby, 10)) return true;
        }
        return false;
    }
    private static boolean hasLinkage(Player player, int bit) {
        if (countCharmItems(player, Moditems.Hearts_Gather_As_One.get()) == 0) return false;
        return (heartsFlags(player) & (1 << bit)) != 0;
    }

    /** 联动：命中后的附加效果 */
    private void onHeartsLinkagePost(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        // 宠物同袍：只处理"大地"护盾追加（其余联动需要佩戴者本人）
        if (!(event.getSource().getEntity() instanceof Player)) {
            if (!(event.getSource().getEntity() instanceof net.minecraft.world.entity.LivingEntity petAttacker)) return;
            if (!petAttacker.hasEffect(ModEffects.COMRADE)) return;
            if (!comradeOwnerHasLinkage(petAttacker, 12)) return;
            if (!(event.getEntity() instanceof net.minecraft.world.entity.LivingEntity petTarget)) return;
            if (petTarget.isDeadOrDying()) return;

            float petShield = petAttacker.getAbsorptionAmount();
            if (petShield > 0.0f) {
                hurtThroughArmor(petTarget, petShield * 0.80f, null);
            }
            return;
        }
        if (!(event.getSource().getEntity() instanceof Player attacker)) return;
        if (attacker == event.getEntity()) return;
        if (attacker.level().isClientSide()) return;
        if (!(event.getEntity() instanceof net.minecraft.world.entity.LivingEntity target)) return;
        boolean heartsWearer = countCharmItems(attacker, Moditems.Hearts_Gather_As_One.get()) > 0;
        boolean comrade = attacker.hasEffect(ModEffects.COMRADE);

        if (!heartsWearer && !comrade) return;

        float dmg = event.getNewDamage();
        if (dmg <= 0.0f) return;

        // 海洋：目标带风化/灼烧/触电/裂伤时追加 80%
        if (heartsWearer && hasLinkage(attacker, 9)
                && (target.hasEffect(ModEffects.SHOCK) || target.hasEffect(ModEffects.BURN)
                    || target.hasEffect(ModEffects.WIND_SHEAR) || target.hasEffect(ModEffects.BLEED))
                && !target.isDeadOrDying()) {
            hurtThroughArmor(target, dmg * 0.80f, attacker);
        }

        // 大地：佩戴者/同袍攻击追加当前护盾量 80%
        boolean earthActive = (heartsWearer && hasLinkage(attacker, 12))
                || (comrade && comradeOwnerHasLinkage(attacker, 12));

        if (earthActive && !target.isDeadOrDying()) {
            float shield = attacker.getAbsorptionAmount();
            if (shield > 0.0f) {
                hurtThroughArmor(target, shield * 0.80f, attacker);
            }
        }

        // 岁月：攻击 +1 忆质
        if (heartsWearer && hasLinkage(attacker, 11)) {
            addEssence(attacker, 1);
        }

        // 理性：目标获得 3 级弱点，佩戴者与队友获得【真知】
        if (heartsWearer && hasLinkage(attacker, 5)) {
            target.addEffect(new MobEffectInstance(ModEffects.WEAKNESS, 300, 2, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()), attacker);

            attacker.addEffect(new MobEffectInstance(ModEffects.TRUTH, 200, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()));

            if (attacker.level() instanceof ServerLevel serverLevel) {
                for (var ally : getAllies(attacker, 5.0)) {
                    if (ally == attacker) continue;
                    if (ally.distanceToSqr(attacker) > 25.0) continue;
                    ally.addEffect(new MobEffectInstance(ModEffects.TRUTH, 200, 0, false, com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get(), com.xiaoleikt.chimera.Config.SHOW_ALL_EFFECTS.get()), attacker);
                }
            }
        }
    }
    /** 联动诗篇：攻击后回饥饿 */
    private void onHeartsLinkageFood(net.neoforged.neoforge.event.entity.living.LivingDamageEvent.Post event) {
        if (isSkillDamage()) return;   // 跳过技能伤害触发的攻击监听，避免递归
        if (!(event.getSource().getEntity() instanceof Player attacker)) return;
        if (attacker == event.getEntity()) return;
        if (attacker.level().isClientSide()) return;
        if (countCharmItems(attacker, Moditems.Hearts_Gather_As_One.get()) == 0) return;

        int flags = heartsFlags(attacker);
        int food = 0;
        if ((flags & (1 << 1)) != 0) food += 70;   // 浪漫
        if ((flags & (1 << 6)) != 0) food += 24;   // 天空
        if ((flags & (1 << 9)) != 0) food += 60;   // 海洋

        if (food > 0) restoreFoodOverflow(attacker, food);
    }
    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
        // Do something when the server starts
        LOGGER.info("HELLO from server starting");
    }
}
