package ru.notebuns.fluidfix;

import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Keeps fluids out of Create Simulated physics assemblies.
 *
 * Source reconstructed from the 1.0.0 release jar; behaviour is unchanged.
 */
@Mod("sim_fluid_assembly_fix")
public class SimFluidAssemblyFixMod {
    public static final Logger LOGGER = LoggerFactory.getLogger("SimFluidAssemblyFix");

    public SimFluidAssemblyFixMod() {
        LOGGER.info("SimFluidAssemblyFix v1.0.0 loaded, Physics Assembler will not assemble fluid blocks");
    }
}
