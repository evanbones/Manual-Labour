package com.evandev.manual_labour.mixin.create;

import com.evandev.manual_labour.Constants;
import com.evandev.manual_labour.content.block.entity.MortarBlockEntity;
import com.moulberry.mixinconstraints.annotations.IfModLoaded;
import com.simibubi.create.api.equipment.goggles.IHaveGoggleInformation;
import com.simibubi.create.foundation.utility.CreateLang;
import net.createmod.catnip.lang.LangBuilder;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.capability.IFluidHandler;
import net.neoforged.neoforge.items.IItemHandler;
import org.spongepowered.asm.mixin.Mixin;

import java.util.ArrayList;
import java.util.List;

@IfModLoaded("create")
@Mixin(MortarBlockEntity.class)
public abstract class MortarGoggleInfoMixin implements IHaveGoggleInformation {

    @Override
    public boolean addToGoggleTooltip(List<Component> tooltip, boolean isPlayerSneaking) {
        MortarBlockEntity mortar = (MortarBlockEntity) (Object) this;
        int header = tooltip.size();
        new LangBuilder(Constants.MOD_ID).translate("gui.goggles.mortar_contents").forGoggles(tooltip);
        boolean empty = true;
        IItemHandler items = mortar.getItemHandler();
        for (int i = 0; i < items.getSlots(); i++) {
            ItemStack stack = items.getStackInSlot(i);
            if (stack.isEmpty()) {
                continue;
            }
            CreateLang.text("")
                    .add(Component.translatable(stack.getDescriptionId()).withStyle(ChatFormatting.GRAY))
                    .add(CreateLang.text(" x" + stack.getCount()).style(ChatFormatting.GREEN))
                    .forGoggles(tooltip, 1);
            empty = false;
        }
        IFluidHandler fluids = mortar.getFluidHandler();
        List<FluidStack> merged = new ArrayList<>();
        for (int i = 0; i < fluids.getTanks(); i++) {
            FluidStack fluid = fluids.getFluidInTank(i);
            if (fluid.isEmpty()) {
                continue;
            }
            FluidStack same = merged.stream().filter(f -> FluidStack.isSameFluidSameComponents(f, fluid)).findFirst().orElse(null);
            if (same != null) {
                same.grow(fluid.getAmount());
            } else {
                merged.add(fluid.copy());
            }
        }
        LangBuilder mb = CreateLang.translate("generic.unit.millibuckets");
        for (FluidStack fluid : merged) {
            CreateLang.text("")
                    .add(CreateLang.fluidName(fluid).add(CreateLang.text(" ")).style(ChatFormatting.GRAY)
                            .add(CreateLang.number(fluid.getAmount()).add(mb).style(ChatFormatting.BLUE)))
                    .forGoggles(tooltip, 1);
            empty = false;
        }
        if (empty) {
            tooltip.remove(header);
        }
        return true;
    }
}
