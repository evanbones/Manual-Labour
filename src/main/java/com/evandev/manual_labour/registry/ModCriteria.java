package com.evandev.manual_labour.registry;

import com.evandev.manual_labour.Constants;
import com.evandev.manual_labour.compat.create.impl.millstone.HitchMillstoneTrigger;
import net.minecraft.advancements.CriterionTrigger;
import net.minecraft.core.registries.Registries;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModCriteria {
    public static final DeferredRegister<CriterionTrigger<?>> TRIGGERS = DeferredRegister.create(Registries.TRIGGER_TYPE, Constants.MOD_ID);

    public static final DeferredHolder<CriterionTrigger<?>, HitchMillstoneTrigger> HITCH_MILLSTONE =
            TRIGGERS.register("hitch_millstone", HitchMillstoneTrigger::new);
}
