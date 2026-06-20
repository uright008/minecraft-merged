package net.minecraft.world.level.levelgen.structure.templatesystem;

import com.mojang.serialization.MapCodec;
import java.util.function.Supplier;

public class NopProcessor implements StructureProcessor {
	public static final MapCodec<NopProcessor> MAP_CODEC = MapCodec.unit((Supplier<NopProcessor>)(() -> NopProcessor.INSTANCE));
	public static final NopProcessor INSTANCE = new NopProcessor();

	private NopProcessor() {
	}

	@Override
	public MapCodec<NopProcessor> codec() {
		return MAP_CODEC;
	}
}
