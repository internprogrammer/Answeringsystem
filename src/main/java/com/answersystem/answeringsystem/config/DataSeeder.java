package com.answersystem.answeringsystem.config;

import com.answersystem.answeringsystem.entity.FraudCase;
import com.answersystem.answeringsystem.entity.KnowledgeArticle;
import com.answersystem.answeringsystem.entity.TestQuestion;
import com.answersystem.answeringsystem.entity.User;
import com.answersystem.answeringsystem.entity.UserRole;
import com.answersystem.answeringsystem.repository.FraudCaseRepository;
import com.answersystem.answeringsystem.repository.KnowledgeArticleRepository;
import com.answersystem.answeringsystem.repository.TestQuestionRepository;
import com.answersystem.answeringsystem.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * 初始化示例数据（文章、案例、题库）。
 */
@Component
public class DataSeeder implements CommandLineRunner {
	private final KnowledgeArticleRepository articleRepository;
	private final FraudCaseRepository caseRepository;
	private final TestQuestionRepository questionRepository;
	private final UserRepository userRepository;

	public DataSeeder(KnowledgeArticleRepository articleRepository,
					  FraudCaseRepository caseRepository,
					  TestQuestionRepository questionRepository,
					  UserRepository userRepository) {
		this.articleRepository = articleRepository;
		this.caseRepository = caseRepository;
		this.questionRepository = questionRepository;
		this.userRepository = userRepository;
	}

	@Override
	public void run(String... args) {
		User admin = userRepository.findByStudentNo("admin").orElseGet(() -> {
			User user = new User();
			user.setStudentNo("admin");
			user.setUsername("管理员");
			user.setRole(UserRole.ADMIN);
			return userRepository.save(user);
		});

		if (articleRepository.count() == 0) {
			List<KnowledgeArticle> articles = List.of(
				buildArticle(admin.getId(), "常见诈骗类型速查", "诈骗类型",
					"常见诈骗类型包括刷单返利、冒充公检法、冒充客服退款、虚假贷款、网络交友诱导转账等。识别关键在于核实身份、拒绝转账、官方渠道确认。", "刷单,冒充,退款"),
				buildArticle(admin.getId(), "校园贷风险与防范", "防范技巧",
					"校园贷往往以“低利率、快速到账”吸引学生，实际隐藏高额利息与服务费。遇到贷款需求务必选择正规金融机构，谨慎提供个人信息。", "校园贷,借贷"),
				buildArticle(admin.getId(), "冒充公检法诈骗识别", "诈骗类型",
					"真警察不会通过电话要求转账。遇到“涉案”“冻结账户”等说法，请立即挂断并拨打110或反诈专线核实。", "公检法,涉案"),
				buildArticle(admin.getId(), "刷单返利骗局揭秘", "诈骗类型",
					"刷单返利常以小额返利建立信任，随后诱导大额充值。务必牢记“刷单违法、刷单即骗”，不要贪图小利。", "刷单,返利"),
				buildArticle(admin.getId(), "电商客服退款骗术", "诈骗类型",
					"骗子冒充客服以“商品质量问题”“快递丢失”诱导点击链接或转账。正规客服不会要求提供验证码或转账。", "客服,退款"),
				buildArticle(admin.getId(), "反诈安全小贴士", "防范技巧",
					"牢记“三不一多”：不轻信、不透露、不转账，多核实。看到可疑信息及时咨询老师或家人。", "小贴士,防范")
			);
			articleRepository.saveAll(articles);
		}

		if (caseRepository.count() == 0) {
			List<FraudCase> cases = List.of(
				buildCase(admin.getId(), "刷单返利被骗案例", "刷单返利",
					"学生收到兼职刷单广告，前两单返利正常。",
					"骗子要求连续完成大额任务并垫付资金。",
					"受害者为拿回本金继续转账，最终被骗。",
					"任何刷单都是诈骗，发现异常立即止损。",
					"校内反诈宣讲"),
				buildCase(admin.getId(), "冒充公检法诈骗", "冒充公检法",
					"受害者接到“涉案电话”，被要求配合调查。",
					"骗子伪造“通缉令”，诱导转账“保证金”。",
					"受害者恐慌转账后失联。",
					"公检法不会电话办案或收取保证金。",
					"公安反诈平台"),
				buildCase(admin.getId(), "冒充客服退款", "冒充客服",
					"购物后接到“客服”电话称商品问题。",
					"诱导下载App并共享屏幕，转走余额。",
					"账号被远程控制，资金被转走。",
					"退款请在官方平台操作，不要共享屏幕。",
					"央视新闻报道"),
				buildCase(admin.getId(), "虚假贷款诈骗", "虚假贷款",
					"学生急用钱申请“秒批贷款”。",
					"以“解冻费”“保证金”为由多次转账。",
					"转账后对方失联。",
					"正规贷款不会要求先交费。",
					"地方公安通报"),
				buildCase(admin.getId(), "交友诱导转账", "网络交友",
					"网上认识“对象”，感情升温后提出借钱。",
					"以投资、看病等理由多次借款。",
					"转账后被拉黑。",
					"陌生网友要求转账务必拒绝。",
					"人民日报反诈专题")
			);
			caseRepository.saveAll(cases);
		}

		if (questionRepository.count() == 0) {
			List<TestQuestion> questions = List.of(
				buildQuestion(admin.getId(), "刷单返利", "以下哪种行为最可能是刷单骗局？",
					"要求先垫付并承诺高额返利", "官方平台内付款", "线下现金支付", "通过校园财务报销", "A",
					"刷单返利以垫付与高额返利为诱饵。"),
				buildQuestion(admin.getId(), "冒充公检法", "接到自称警察要求转账“保证金”，正确做法是？",
					"立即转账", "挂断并拨打110核实", "下载对方App", "向对方提供验证码", "B",
					"公检法不会通过电话要求转账，需官方核实。"),
				buildQuestion(admin.getId(), "网络交友", "网恋对象提出投资理财并要求转账，应该？",
					"立刻转账", "先小额试试", "拒绝并核实", "让对方先发礼物", "C",
					"陌生人要求转账要拒绝并核实。"),
				buildQuestion(admin.getId(), "冒充客服", "客服要求你提供短信验证码用于退款，正确做法是？",
					"提供验证码", "截图验证码", "拒绝并官方渠道联系", "转账后再协商", "C",
					"验证码是资金安全的重要凭证，不能提供。"),
				buildQuestion(admin.getId(), "校园贷", "校园贷常见风险是？",
					"利息公开透明", "无任何手续费", "隐藏高额利息与服务费", "只需身份证", "C",
					"校园贷常隐藏高额费用。"),
				buildQuestion(admin.getId(), "中奖诈骗", "收到“中奖”信息后，应？",
					"先交税费", "转发给同学", "核实官方渠道", "马上领奖", "C",
					"中奖信息需官方渠道核实。"),
				buildQuestion(admin.getId(), "兼职诈骗", "兼职群要求先交押金，正确处理是？",
					"交押金", "拒绝并退出", "先交一半", "让朋友先交", "B",
					"正规兼职不会要求先交押金。"),
				buildQuestion(admin.getId(), "电话诈骗", "来电显示“官方电话”就一定可信？",
					"是", "不是", "看心情", "必须接听", "B",
					"来电显示可能被伪造。"),
				buildQuestion(admin.getId(), "转账安全", "转账前最重要的一步是？",
					"快速转账", "多核实身份", "截图保存", "修改密码", "B",
					"多核实身份可降低被骗风险。"),
				buildQuestion(admin.getId(), "账号安全", "以下哪项做法更安全？",
					"共享账号密码", "使用弱密码", "开启双重验证", "重复使用密码", "C",
					"双重验证可显著提升账号安全。")
			);
			questionRepository.saveAll(questions);
		}
	}

	private KnowledgeArticle buildArticle(Long adminId, String title, String category, String content, String tags) {
		KnowledgeArticle article = new KnowledgeArticle();
		article.setTitle(title);
		article.setCategory(category);
		article.setContent(content);
		article.setTags(tags);
		article.setPublished(true);
		article.setCreatedBy(adminId);
		return article;
	}

	private FraudCase buildCase(Long adminId, String title, String fraudType, String description,
								String method, String process, String prevention, String source) {
		FraudCase fraudCase = new FraudCase();
		fraudCase.setTitle(title);
		fraudCase.setFraudType(fraudType);
		fraudCase.setDescription(description);
		fraudCase.setMethod(method);
		fraudCase.setProcess(process);
		fraudCase.setPrevention(prevention);
		fraudCase.setSource(source);
		fraudCase.setCreatedBy(adminId);
		return fraudCase;
	}

	private TestQuestion buildQuestion(Long adminId, String category, String content,
									  String optionA, String optionB, String optionC, String optionD,
									  String correctOption, String analysis) {
		TestQuestion question = new TestQuestion();
		question.setCategory(category);
		question.setContent(content);
		question.setOptionA(optionA);
		question.setOptionB(optionB);
		question.setOptionC(optionC);
		question.setOptionD(optionD);
		question.setCorrectOption(correctOption);
		question.setAnalysis(analysis);
		question.setPublished(true);
		question.setCreatedBy(adminId);
		return question;
	}
}
