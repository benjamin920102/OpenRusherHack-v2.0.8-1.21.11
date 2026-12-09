package rebuild.com.github.weisj.jsvg.rh.nodes.filter;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs com/github/weisj/jsvg/rh/nodes/filter/FeTurbulence$TurbulenceChannel.class
public final class FeTurbulence$TurbulenceChannelDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
new Part0(classWriter).emit();
new Part1(classWriter).emit();
return classWriter.toByteArray();
}
private static final class Part0 implements Opcodes {
final ClassWriter classWriter;
Part0(ClassWriter classWriter){this.classWriter=classWriter;}
void emit() throws Exception {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
classWriter.visit(V1_8, ACC_PUBLIC | ACC_FINAL | ACC_SUPER, "com/github/weisj/jsvg/rh/nodes/filter/FeTurbulence$TurbulenceChannel", null, "java/lang/Object", new String[] { "com/github/weisj/jsvg/rh/nodes/filter/Channel", "com/github/weisj/jsvg/rh/nodes/filter/PixelProvider" });
classWriter.visitSource("FeTurbulence.java", null);
classWriter.visitInnerClass("com/github/weisj/jsvg/rh/nodes/filter/FeTurbulence$TurbulenceChannel", "com/github/weisj/jsvg/rh/nodes/filter/FeTurbulence", "TurbulenceChannel", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);
classWriter.visitInnerClass("com/github/weisj/jsvg/rh/nodes/filter/FeTurbulence$Type", "com/github/weisj/jsvg/rh/nodes/filter/FeTurbulence", "Type", ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM);
classWriter.visitInnerClass("com/github/weisj/jsvg/rh/geometry/noise/PerlinTurbulence$StitchInfo", "com/github/weisj/jsvg/rh/geometry/noise/PerlinTurbulence", "StitchInfo", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);
classWriter.visitInnerClass("java/awt/geom/Rectangle2D$Double", "java/awt/geom/Rectangle2D", "Double", ACC_PUBLIC | ACC_STATIC);
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "perlinTurbulence", "Lcom/github/weisj/jsvg/rh/geometry/noise/PerlinTurbulence;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "channels", "[D", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "imageWidth", "I", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "imageHeight", "I", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "type", "Lcom/github/weisj/jsvg/rh/nodes/filter/FeTurbulence$Type;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "tileBounds", "Ljava/awt/geom/Rectangle2D;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE, "bufferedImage", "Ljava/awt/image/BufferedImage;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Ljava/awt/geom/Rectangle2D;IIFIDDLcom/github/weisj/jsvg/rh/nodes/filter/FeTurbulence$Type;)V", null, null);
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369098752, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(8, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(0, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(112, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(104, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ICONST_4);
methodVisitor.visitIntInsn(NEWARRAY, T_DOUBLE);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/nodes/filter/FeTurbulence$TurbulenceChannel", "channels", "[D");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(113, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/nodes/filter/FeTurbulence$TurbulenceChannel", "tileBounds", "Ljava/awt/geom/Rectangle2D;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(114, label3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/nodes/filter/FeTurbulence$TurbulenceChannel", "imageWidth", "I");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(115, label4);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ILOAD, 3);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/nodes/filter/FeTurbulence$TurbulenceChannel", "imageHeight", "I");
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(116, label5);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 10);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/nodes/filter/FeTurbulence$TurbulenceChannel", "type", "Lcom/github/weisj/jsvg/rh/nodes/filter/FeTurbulence$Type;");
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(117, label6);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/geometry/noise/PerlinTurbulence");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(FLOAD, 4);
methodVisitor.visitInsn(F2I);
methodVisitor.visitVarInsn(ILOAD, 5);
methodVisitor.visitVarInsn(DLOAD, 6);
methodVisitor.visitVarInsn(DLOAD, 8);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/geometry/noise/PerlinTurbulence", "<init>", "(IIDD)V", false);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/nodes/filter/FeTurbulence$TurbulenceChannel", "perlinTurbulence", "Lcom/github/weisj/jsvg/rh/geometry/noise/PerlinTurbulence;");
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(118, label7);
methodVisitor.visitInsn(RETURN);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/filter/FeTurbulence$TurbulenceChannel;", null, label0, label8, 0);
methodVisitor.visitLocalVariable("tileBounds", "Ljava/awt/geom/Rectangle2D;", null, label0, label8, 1);
methodVisitor.visitLocalVariable("imageWidth", "I", null, label0, label8, 2);
methodVisitor.visitLocalVariable("imageHeight", "I", null, label0, label8, 3);
methodVisitor.visitLocalVariable("seed", "F", null, label0, label8, 4);
methodVisitor.visitLocalVariable("octaves", "I", null, label0, label8, 5);
methodVisitor.visitLocalVariable("xFrequency", "D", null, label0, label8, 6);
methodVisitor.visitLocalVariable("yFrequency", "D", null, label0, label8, 8);
methodVisitor.visitLocalVariable("type", "Lcom/github/weisj/jsvg/rh/nodes/filter/FeTurbulence$Type;", null, label0, label8, 10);
methodVisitor.visitMaxs(9, 11);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "ensureImageBackingStore", "()Ljava/awt/image/BufferedImage;", null, null);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(335544320, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(121, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/filter/FeTurbulence$TurbulenceChannel", "bufferedImage", "Ljava/awt/image/BufferedImage;");
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFNONNULL, label1);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(122, label2);
methodVisitor.visitIntInsn(SIPUSH, 1004);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/awt/color/ColorSpace", "getInstance", "(I)Ljava/awt/color/ColorSpace;", false);
methodVisitor.visitVarInsn(ASTORE, 1);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(123, label3);
methodVisitor.visitTypeInsn(NEW, "java/awt/image/DirectColorModel");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitIntInsn(BIPUSH, 32);
methodVisitor.visitLdcInsn(new Integer(16711680));
methodVisitor.visitLdcInsn(new Integer(65280));
methodVisitor.visitIntInsn(SIPUSH, 255);
methodVisitor.visitLdcInsn(new Integer(-16777216));
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(ICONST_3);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/awt/image/DirectColorModel", "<init>", "(Ljava/awt/color/ColorSpace;IIIIIZI)V", false);
methodVisitor.visitVarInsn(ASTORE, 2);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(125, label4);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/filter/FeTurbulence$TurbulenceChannel", "imageWidth", "I");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/filter/FeTurbulence$TurbulenceChannel", "imageHeight", "I");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/image/ColorModel", "createCompatibleWritableRaster", "(II)Ljava/awt/image/WritableRaster;", false);
methodVisitor.visitVarInsn(ASTORE, 3);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(126, label5);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitTypeInsn(NEW, "java/awt/image/BufferedImage");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/awt/image/BufferedImage", "<init>", "(Ljava/awt/image/ColorModel;Ljava/awt/image/WritableRaster;ZLjava/util/Hashtable;)V", false);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/nodes/filter/FeTurbulence$TurbulenceChannel", "bufferedImage", "Ljava/awt/image/BufferedImage;");
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(128, label6);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/image/WritableRaster", "getWidth", "()I", false);
methodVisitor.visitVarInsn(ISTORE, 4);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(129, label7);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/image/WritableRaster", "getHeight", "()I", false);
methodVisitor.visitVarInsn(ISTORE, 5);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(131, label8);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/filter/FeTurbulence$TurbulenceChannel", "tileBounds", "Ljava/awt/geom/Rectangle2D;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/geom/Rectangle2D", "getWidth", "()D", false);
methodVisitor.visitVarInsn(ILOAD, 4);
methodVisitor.visitInsn(I2D);
methodVisitor.visitInsn(DDIV);
methodVisitor.visitVarInsn(DSTORE, 6);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(132, label9);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/filter/FeTurbulence$TurbulenceChannel", "tileBounds", "Ljava/awt/geom/Rectangle2D;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/geom/Rectangle2D", "getHeight", "()D", false);
methodVisitor.visitVarInsn(ILOAD, 5);
methodVisitor.visitInsn(I2D);
methodVisitor.visitInsn(DDIV);
methodVisitor.visitVarInsn(DSTORE, 8);
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(134, label10);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/filter/FeTurbulence$TurbulenceChannel", "tileBounds", "Ljava/awt/geom/Rectangle2D;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/geom/Rectangle2D", "getX", "()D", false);
methodVisitor.visitVarInsn(DSTORE, 10);
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitLineNumber(135, label11);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/filter/FeTurbulence$TurbulenceChannel", "tileBounds", "Ljava/awt/geom/Rectangle2D;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/geom/Rectangle2D", "getY", "()D", false);
methodVisitor.visitVarInsn(DSTORE, 12);
Label label12 = new Label();
methodVisitor.visitLabel(label12);
methodVisitor.visitLineNumber(137, label12);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/filter/FeTurbulence$TurbulenceChannel", "type", "Lcom/github/weisj/jsvg/rh/nodes/filter/FeTurbulence$Type;");
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/nodes/filter/FeTurbulence$Type", "fractalNoise", "Lcom/github/weisj/jsvg/rh/nodes/filter/FeTurbulence$Type;");
Label label13 = new Label();
methodVisitor.visitJumpInsn(IF_ACMPNE, label13);
methodVisitor.visitInsn(ICONST_1);
Label label14 = new Label();
methodVisitor.visitJumpInsn(GOTO, label14);
methodVisitor.visitLabel(label13);
methodVisitor.visitFrame(Opcodes.F_FULL, 10, new Object[] {"com/github/weisj/jsvg/rh/nodes/filter/FeTurbulence$TurbulenceChannel", "java/awt/color/ColorSpace", "java/awt/image/ColorModel", "java/awt/image/WritableRaster", Opcodes.INTEGER, Opcodes.INTEGER, Opcodes.DOUBLE, Opcodes.DOUBLE, Opcodes.DOUBLE, Opcodes.DOUBLE}, 0, new Object[] {});
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLabel(label14);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {Opcodes.INTEGER});
methodVisitor.visitVarInsn(ISTORE, 14);
Label label15 = new Label();
methodVisitor.visitLabel(label15);
methodVisitor.visitLineNumber(139, label15);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/util/ImageUtil", "getINT_RGBA_DataBank", "(Ljava/awt/image/Raster;)[I", false);
methodVisitor.visitVarInsn(ASTORE, 15);
Label label16 = new Label();
methodVisitor.visitLabel(label16);
methodVisitor.visitLineNumber(140, label16);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/util/ImageUtil", "getINT_RGBA_DataAdjust", "(Ljava/awt/image/Raster;)I", false);
methodVisitor.visitVarInsn(ISTORE, 16);
Label label17 = new Label();
methodVisitor.visitLabel(label17);
methodVisitor.visitLineNumber(141, label17);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/util/ImageUtil", "getINT_RGBA_DataOffset", "(Ljava/awt/image/Raster;)I", false);
methodVisitor.visitVarInsn(ISTORE, 17);
Label label18 = new Label();
methodVisitor.visitLabel(label18);
methodVisitor.visitLineNumber(143, label18);
methodVisitor.visitVarInsn(DLOAD, 12);
methodVisitor.visitVarInsn(DSTORE, 18);
Label label19 = new Label();
methodVisitor.visitLabel(label19);
methodVisitor.visitLineNumber(144, label19);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(ISTORE, 20);
Label label20 = new Label();
methodVisitor.visitLabel(label20);
methodVisitor.visitFrame(Opcodes.F_FULL, 16, new Object[] {"com/github/weisj/jsvg/rh/nodes/filter/FeTurbulence$TurbulenceChannel", "java/awt/color/ColorSpace", "java/awt/image/ColorModel", "java/awt/image/WritableRaster", Opcodes.INTEGER, Opcodes.INTEGER, Opcodes.DOUBLE, Opcodes.DOUBLE, Opcodes.DOUBLE, Opcodes.DOUBLE, Opcodes.INTEGER, "[I", Opcodes.INTEGER, Opcodes.INTEGER, Opcodes.DOUBLE, Opcodes.INTEGER}, 0, new Object[] {});
methodVisitor.visitVarInsn(ILOAD, 20);
methodVisitor.visitVarInsn(ILOAD, 5);
methodVisitor.visitJumpInsn(IF_ICMPGE, label1);
Label label21 = new Label();
methodVisitor.visitLabel(label21);
methodVisitor.visitLineNumber(145, label21);
methodVisitor.visitVarInsn(DLOAD, 10);
methodVisitor.visitVarInsn(DSTORE, 21);
Label label22 = new Label();
methodVisitor.visitLabel(label22);
methodVisitor.visitLineNumber(146, label22);
methodVisitor.visitVarInsn(ILOAD, 17);
methodVisitor.visitVarInsn(ILOAD, 4);
methodVisitor.visitInsn(IADD);
methodVisitor.visitVarInsn(ISTORE, 23);
Label label23 = new Label();
methodVisitor.visitLabel(label23);
methodVisitor.visitFrame(Opcodes.F_APPEND,2, new Object[] {Opcodes.DOUBLE, Opcodes.INTEGER}, 0, null);
methodVisitor.visitVarInsn(ILOAD, 17);
methodVisitor.visitVarInsn(ILOAD, 23);
Label label24 = new Label();
methodVisitor.visitJumpInsn(IF_ICMPGE, label24);
Label label25 = new Label();
methodVisitor.visitLabel(label25);
methodVisitor.visitLineNumber(147, label25);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/filter/FeTurbulence$TurbulenceChannel", "perlinTurbulence", "Lcom/github/weisj/jsvg/rh/geometry/noise/PerlinTurbulence;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/filter/FeTurbulence$TurbulenceChannel", "channels", "[D");
methodVisitor.visitVarInsn(DLOAD, 21);
methodVisitor.visitVarInsn(DLOAD, 18);
methodVisitor.visitVarInsn(ILOAD, 14);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/geometry/noise/PerlinTurbulence", "turbulence", "([DDDZLcom/github/weisj/jsvg/rh/geometry/noise/PerlinTurbulence$StitchInfo;Ljava/awt/geom/Rectangle2D$Double;)V", false);
Label label26 = new Label();
methodVisitor.visitLabel(label26);
methodVisitor.visitLineNumber(148, label26);
methodVisitor.visitVarInsn(ALOAD, 15);
methodVisitor.visitVarInsn(ILOAD, 17);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/filter/FeTurbulence$TurbulenceChannel", "channels", "[D");
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/nodes/filter/FeTurbulence$TurbulenceChannel", "channelsToRGB", "([D)I", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/image/ColorModel", "getRGB", "(I)I", false);
methodVisitor.visitInsn(IASTORE);
Label label27 = new Label();
methodVisitor.visitLabel(label27);
methodVisitor.visitLineNumber(149, label27);
methodVisitor.visitVarInsn(DLOAD, 21);
methodVisitor.visitVarInsn(DLOAD, 6);
methodVisitor.visitInsn(DADD);
methodVisitor.visitVarInsn(DSTORE, 21);
Label label28 = new Label();
methodVisitor.visitLabel(label28);
methodVisitor.visitLineNumber(146, label28);
methodVisitor.visitIincInsn(17, 1);
methodVisitor.visitJumpInsn(GOTO, label23);
methodVisitor.visitLabel(label24);
methodVisitor.visitLineNumber(151, label24);
methodVisitor.visitFrame(Opcodes.F_CHOP,1, null, 0, null);
methodVisitor.visitVarInsn(DLOAD, 18);
methodVisitor.visitVarInsn(DLOAD, 8);
methodVisitor.visitInsn(DADD);
methodVisitor.visitVarInsn(DSTORE, 18);
Label label29 = new Label();
methodVisitor.visitLabel(label29);
methodVisitor.visitLineNumber(152, label29);
methodVisitor.visitVarInsn(ILOAD, 17);
methodVisitor.visitVarInsn(ILOAD, 16);
methodVisitor.visitInsn(IADD);
methodVisitor.visitVarInsn(ISTORE, 17);
Label label30 = new Label();
methodVisitor.visitLabel(label30);
methodVisitor.visitLineNumber(144, label30);
methodVisitor.visitIincInsn(20, 1);
methodVisitor.visitJumpInsn(GOTO, label20);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(155, label1);
methodVisitor.visitFrame(Opcodes.F_FULL, 1, new Object[] {"com/github/weisj/jsvg/rh/nodes/filter/FeTurbulence$TurbulenceChannel"}, 0, new Object[] {});
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/filter/FeTurbulence$TurbulenceChannel", "bufferedImage", "Ljava/awt/image/BufferedImage;");
methodVisitor.visitInsn(ARETURN);
Label label31 = new Label();
methodVisitor.visitLabel(label31);
methodVisitor.visitLocalVariable("end", "I", null, label23, label24, 23);
methodVisitor.visitLocalVariable("point0", "D", null, label22, label30, 21);
methodVisitor.visitLocalVariable("i", "I", null, label20, label1, 20);
methodVisitor.visitLocalVariable("cs", "Ljava/awt/color/ColorSpace;", null, label3, label1, 1);
methodVisitor.visitLocalVariable("cm", "Ljava/awt/image/ColorModel;", null, label4, label1, 2);
methodVisitor.visitLocalVariable("dest", "Ljava/awt/image/WritableRaster;", null, label5, label1, 3);
methodVisitor.visitLocalVariable("w", "I", null, label7, label1, 4);
methodVisitor.visitLocalVariable("h", "I", null, label8, label1, 5);
methodVisitor.visitLocalVariable("scaleX", "D", null, label9, label1, 6);
methodVisitor.visitLocalVariable("scaleY", "D", null, label10, label1, 8);
methodVisitor.visitLocalVariable("startX", "D", null, label11, label1, 10);
methodVisitor.visitLocalVariable("startY", "D", null, label12, label1, 12);
methodVisitor.visitLocalVariable("fractalNoise", "Z", null, label15, label1, 14);
methodVisitor.visitLocalVariable("destPixels", "[I", null, label16, label1, 15);
methodVisitor.visitLocalVariable("dstAdjust", "I", null, label17, label1, 16);
methodVisitor.visitLocalVariable("dp", "I", null, label18, label1, 17);
methodVisitor.visitLocalVariable("point1", "D", null, label19, label1, 18);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/filter/FeTurbulence$TurbulenceChannel;", null, label0, label31, 0);
methodVisitor.visitMaxs(10, 24);
methodVisitor.visitEnd();
}
}
}
private static final class Part1 implements Opcodes {
final ClassWriter classWriter;
Part1(ClassWriter classWriter){this.classWriter=classWriter;}
void emit() throws Exception {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "producer", "()Ljava/awt/image/ImageProducer;", null, null);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(335544320, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(160, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/nodes/filter/FeTurbulence$TurbulenceChannel", "ensureImageBackingStore", "()Ljava/awt/image/BufferedImage;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/image/BufferedImage", "getSource", "()Ljava/awt/image/ImageProducer;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/filter/FeTurbulence$TurbulenceChannel;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "toBufferedImageNonAliased", "(Lcom/github/weisj/jsvg/rh/renderer/RenderContext;)Ljava/awt/image/BufferedImage;", null, null);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(335544320, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369098752, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(1, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(0, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(165, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/nodes/filter/FeTurbulence$TurbulenceChannel", "ensureImageBackingStore", "()Ljava/awt/image/BufferedImage;", false);
methodVisitor.visitVarInsn(ASTORE, 2);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(166, label1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/image/BufferedImage", "getColorModel", "()Ljava/awt/image/ColorModel;", false);
methodVisitor.visitVarInsn(ASTORE, 3);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(167, label2);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/image/BufferedImage", "copyData", "(Ljava/awt/image/WritableRaster;)Ljava/awt/image/WritableRaster;", false);
methodVisitor.visitVarInsn(ASTORE, 4);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(168, label3);
methodVisitor.visitTypeInsn(NEW, "java/awt/image/BufferedImage");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/awt/image/ColorModel", "isAlphaPremultiplied", "()Z", false);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/awt/image/BufferedImage", "<init>", "(Ljava/awt/image/ColorModel;Ljava/awt/image/WritableRaster;ZLjava/util/Hashtable;)V", false);
methodVisitor.visitInsn(ARETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/filter/FeTurbulence$TurbulenceChannel;", null, label0, label4, 0);
methodVisitor.visitLocalVariable("context", "Lcom/github/weisj/jsvg/rh/renderer/RenderContext;", null, label0, label4, 1);
methodVisitor.visitLocalVariable("img", "Ljava/awt/image/BufferedImage;", null, label1, label4, 2);
methodVisitor.visitLocalVariable("cm", "Ljava/awt/image/ColorModel;", null, label2, label4, 3);
methodVisitor.visitLocalVariable("raster", "Ljava/awt/image/WritableRaster;", null, label3, label4, 4);
methodVisitor.visitMaxs(6, 5);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "applyFilter", "(Ljava/awt/image/ImageFilter;)Lcom/github/weisj/jsvg/rh/nodes/filter/Channel;", null, null);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(335544320, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369098752, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(1, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(0, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(173, label0);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/nodes/filter/ImageProducerChannel");
methodVisitor.visitInsn(DUP);
methodVisitor.visitTypeInsn(NEW, "java/awt/image/FilteredImageSource");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/nodes/filter/FeTurbulence$TurbulenceChannel", "producer", "()Ljava/awt/image/ImageProducer;", false);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/awt/image/FilteredImageSource", "<init>", "(Ljava/awt/image/ImageProducer;Ljava/awt/image/ImageFilter;)V", false);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/nodes/filter/ImageProducerChannel", "<init>", "(Ljava/awt/image/ImageProducer;)V", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/filter/FeTurbulence$TurbulenceChannel;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("filter", "Ljava/awt/image/ImageFilter;", null, label0, label1, 1);
methodVisitor.visitMaxs(6, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "pixels", "(Lcom/github/weisj/jsvg/rh/renderer/RenderContext;)Lcom/github/weisj/jsvg/rh/nodes/filter/PixelProvider;", null, null);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(335544320, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369098752, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(1, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(0, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(178, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/filter/FeTurbulence$TurbulenceChannel;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("context", "Lcom/github/weisj/jsvg/rh/renderer/RenderContext;", null, label0, label1, 1);
methodVisitor.visitMaxs(1, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "pixelAt", "(DD)I", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(183, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/filter/FeTurbulence$TurbulenceChannel", "perlinTurbulence", "Lcom/github/weisj/jsvg/rh/geometry/noise/PerlinTurbulence;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/filter/FeTurbulence$TurbulenceChannel", "channels", "[D");
methodVisitor.visitVarInsn(DLOAD, 1);
methodVisitor.visitVarInsn(DLOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/filter/FeTurbulence$TurbulenceChannel", "type", "Lcom/github/weisj/jsvg/rh/nodes/filter/FeTurbulence$Type;");
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/nodes/filter/FeTurbulence$Type", "fractalNoise", "Lcom/github/weisj/jsvg/rh/nodes/filter/FeTurbulence$Type;");
Label label1 = new Label();
methodVisitor.visitJumpInsn(IF_ACMPNE, label1);
methodVisitor.visitInsn(ICONST_1);
Label label2 = new Label();
methodVisitor.visitJumpInsn(GOTO, label2);
methodVisitor.visitLabel(label1);
methodVisitor.visitFrame(Opcodes.F_FULL, 3, new Object[] {"com/github/weisj/jsvg/rh/nodes/filter/FeTurbulence$TurbulenceChannel", Opcodes.DOUBLE, Opcodes.DOUBLE}, 4, new Object[] {"com/github/weisj/jsvg/rh/geometry/noise/PerlinTurbulence", "[D", Opcodes.DOUBLE, Opcodes.DOUBLE});
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLabel(label2);
methodVisitor.visitFrame(Opcodes.F_FULL, 3, new Object[] {"com/github/weisj/jsvg/rh/nodes/filter/FeTurbulence$TurbulenceChannel", Opcodes.DOUBLE, Opcodes.DOUBLE}, 5, new Object[] {"com/github/weisj/jsvg/rh/geometry/noise/PerlinTurbulence", "[D", Opcodes.DOUBLE, Opcodes.DOUBLE, Opcodes.INTEGER});
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/geometry/noise/PerlinTurbulence", "turbulence", "([DDDZLcom/github/weisj/jsvg/rh/geometry/noise/PerlinTurbulence$StitchInfo;Ljava/awt/geom/Rectangle2D$Double;)V", false);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(184, label3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/filter/FeTurbulence$TurbulenceChannel", "channels", "[D");
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/nodes/filter/FeTurbulence$TurbulenceChannel", "channelsToRGB", "([D)I", false);
methodVisitor.visitInsn(IRETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/filter/FeTurbulence$TurbulenceChannel;", null, label0, label4, 0);
methodVisitor.visitLocalVariable("x", "D", null, label0, label4, 1);
methodVisitor.visitLocalVariable("y", "D", null, label0, label4, 3);
methodVisitor.visitMaxs(9, 5);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "channelsToRGB", "([D)I", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(189, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(DALOAD);
methodVisitor.visitInsn(D2I);
methodVisitor.visitVarInsn(ISTORE, 2);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(190, label1);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitIntInsn(SIPUSH, -256);
methodVisitor.visitInsn(IAND);
Label label2 = new Label();
methodVisitor.visitJumpInsn(IFNE, label2);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(191, label3);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitIntInsn(BIPUSH, 16);
methodVisitor.visitInsn(ISHL);
methodVisitor.visitVarInsn(ISTORE, 1);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
Label label5 = new Label();
methodVisitor.visitJumpInsn(GOTO, label5);
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(193, label2);
methodVisitor.visitFrame(Opcodes.F_APPEND,2, new Object[] {Opcodes.TOP, Opcodes.INTEGER}, 0, null);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitLdcInsn(new Integer(-2147483648));
methodVisitor.visitInsn(IAND);
Label label6 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label6);
methodVisitor.visitInsn(ICONST_0);
Label label7 = new Label();
methodVisitor.visitJumpInsn(GOTO, label7);
methodVisitor.visitLabel(label6);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitLdcInsn(new Integer(16711680));
methodVisitor.visitLabel(label7);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {Opcodes.INTEGER});
methodVisitor.visitVarInsn(ISTORE, 1);
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(196, label5);
methodVisitor.visitFrame(Opcodes.F_FULL, 3, new Object[] {"[D", Opcodes.INTEGER, Opcodes.INTEGER}, 0, new Object[] {});
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(DALOAD);
methodVisitor.visitInsn(D2I);
methodVisitor.visitVarInsn(ISTORE, 2);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(197, label8);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitIntInsn(SIPUSH, -256);
methodVisitor.visitInsn(IAND);
Label label9 = new Label();
methodVisitor.visitJumpInsn(IFNE, label9);
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(198, label10);
methodVisitor.visitVarInsn(ILOAD, 1);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitIntInsn(BIPUSH, 8);
methodVisitor.visitInsn(ISHL);
methodVisitor.visitInsn(IOR);
methodVisitor.visitVarInsn(ISTORE, 1);
Label label11 = new Label();
methodVisitor.visitJumpInsn(GOTO, label11);
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(200, label9);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ILOAD, 1);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitLdcInsn(new Integer(-2147483648));
methodVisitor.visitInsn(IAND);
Label label12 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label12);
methodVisitor.visitInsn(ICONST_0);
Label label13 = new Label();
methodVisitor.visitJumpInsn(GOTO, label13);
methodVisitor.visitLabel(label12);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {Opcodes.INTEGER});
methodVisitor.visitLdcInsn(new Integer(65280));
methodVisitor.visitLabel(label13);
methodVisitor.visitFrame(Opcodes.F_FULL, 3, new Object[] {"[D", Opcodes.INTEGER, Opcodes.INTEGER}, 2, new Object[] {Opcodes.INTEGER, Opcodes.INTEGER});
methodVisitor.visitInsn(IOR);
methodVisitor.visitVarInsn(ISTORE, 1);
methodVisitor.visitLabel(label11);
methodVisitor.visitLineNumber(203, label11);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitInsn(DALOAD);
methodVisitor.visitInsn(D2I);
methodVisitor.visitVarInsn(ISTORE, 2);
Label label14 = new Label();
methodVisitor.visitLabel(label14);
methodVisitor.visitLineNumber(204, label14);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitIntInsn(SIPUSH, -256);
methodVisitor.visitInsn(IAND);
Label label15 = new Label();
methodVisitor.visitJumpInsn(IFNE, label15);
Label label16 = new Label();
methodVisitor.visitLabel(label16);
methodVisitor.visitLineNumber(205, label16);
methodVisitor.visitVarInsn(ILOAD, 1);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitInsn(IOR);
methodVisitor.visitVarInsn(ISTORE, 1);
Label label17 = new Label();
methodVisitor.visitJumpInsn(GOTO, label17);
methodVisitor.visitLabel(label15);
methodVisitor.visitLineNumber(207, label15);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ILOAD, 1);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitLdcInsn(new Integer(-2147483648));
methodVisitor.visitInsn(IAND);
Label label18 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label18);
methodVisitor.visitInsn(ICONST_0);
Label label19 = new Label();
methodVisitor.visitJumpInsn(GOTO, label19);
methodVisitor.visitLabel(label18);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {Opcodes.INTEGER});
methodVisitor.visitIntInsn(SIPUSH, 255);
methodVisitor.visitLabel(label19);
methodVisitor.visitFrame(Opcodes.F_FULL, 3, new Object[] {"[D", Opcodes.INTEGER, Opcodes.INTEGER}, 2, new Object[] {Opcodes.INTEGER, Opcodes.INTEGER});
methodVisitor.visitInsn(IOR);
methodVisitor.visitVarInsn(ISTORE, 1);
methodVisitor.visitLabel(label17);
methodVisitor.visitLineNumber(210, label17);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ICONST_3);
methodVisitor.visitInsn(DALOAD);
methodVisitor.visitInsn(D2I);
methodVisitor.visitVarInsn(ISTORE, 2);
Label label20 = new Label();
methodVisitor.visitLabel(label20);
methodVisitor.visitLineNumber(211, label20);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitIntInsn(SIPUSH, -256);
methodVisitor.visitInsn(IAND);
Label label21 = new Label();
methodVisitor.visitJumpInsn(IFNE, label21);
Label label22 = new Label();
methodVisitor.visitLabel(label22);
methodVisitor.visitLineNumber(212, label22);
methodVisitor.visitVarInsn(ILOAD, 1);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitIntInsn(BIPUSH, 24);
methodVisitor.visitInsn(ISHL);
methodVisitor.visitInsn(IOR);
methodVisitor.visitVarInsn(ISTORE, 1);
Label label23 = new Label();
methodVisitor.visitJumpInsn(GOTO, label23);
methodVisitor.visitLabel(label21);
methodVisitor.visitLineNumber(214, label21);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ILOAD, 1);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitLdcInsn(new Integer(-2147483648));
methodVisitor.visitInsn(IAND);
Label label24 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label24);
methodVisitor.visitInsn(ICONST_0);
Label label25 = new Label();
methodVisitor.visitJumpInsn(GOTO, label25);
methodVisitor.visitLabel(label24);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {Opcodes.INTEGER});
methodVisitor.visitLdcInsn(new Integer(-16777216));
methodVisitor.visitLabel(label25);
methodVisitor.visitFrame(Opcodes.F_FULL, 3, new Object[] {"[D", Opcodes.INTEGER, Opcodes.INTEGER}, 2, new Object[] {Opcodes.INTEGER, Opcodes.INTEGER});
methodVisitor.visitInsn(IOR);
methodVisitor.visitVarInsn(ISTORE, 1);
methodVisitor.visitLabel(label23);
methodVisitor.visitLineNumber(217, label23);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ILOAD, 1);
methodVisitor.visitInsn(IRETURN);
Label label26 = new Label();
methodVisitor.visitLabel(label26);
methodVisitor.visitLocalVariable("j", "I", null, label4, label2, 1);
methodVisitor.visitLocalVariable("channels", "[D", null, label0, label26, 0);
methodVisitor.visitLocalVariable("j", "I", null, label5, label26, 1);
methodVisitor.visitLocalVariable("i", "I", null, label1, label26, 2);
methodVisitor.visitMaxs(3, 3);
methodVisitor.visitEnd();
}
classWriter.visitEnd();
}
}
}
