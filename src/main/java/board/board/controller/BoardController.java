package board.board.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import board.board.dto.BoardDto;
import board.board.service.BoardService;

@Controller // 해당 클래스를 컨트롤러로 동작하게 한다.
public class BoardController {
	
	// 서비스 빈 연결
	@Autowired
	private BoardService boardService;
	
	// 게시글 목록
	// 스프링 디스패처가 브라우저에서 호출된 주소와 @RequestMapping 어노테이션의 값이 동일한 메서드를 찾아서 실행
	@RequestMapping("/board/openBoardList.do")
	public ModelAndView openBoardList() throws Exception {
		// 호출된 요청의 결과를 보여 줄 뷰를 지정
		ModelAndView mv = new ModelAndView("/board/boardList");
		
		// "게시글 목록을 조회한다"는 비지니스 로직 수행
		List<BoardDto> list = boardService.selectBoardList();
		// 비지니스 로직의 결과 값을 뷰에 list라는 이름으로 저장
		mv.addObject("list", list);
		
		return mv;
	}
	
	// 게시글 작성 화면 호출
	@RequestMapping("/board/openBoardWrite.do")
	public String openBoardWrite() throws Exception {
		return "/board/boardWrite";
	}
	
	// 게시글 등록(<form>의 action 속성에 지정)
	@RequestMapping("/board/insertBoard.do")
	public String insertBoard(BoardDto board) throws Exception {
		boardService.insertBoard(board);
		return "redirect:/board/openBoardList.do";
	}
	
	// 게시글 상세 화면
	@RequestMapping("/board/openBoardDetail.do")
	public ModelAndView openBoardDetail(@RequestParam("board_idx") int boardIdx) throws Exception {
		ModelAndView mv = new ModelAndView("/board/boardDetail");
		
		BoardDto board = boardService.selectBoardDetail(boardIdx);
		mv.addObject("board", board);
		
		return mv;
	}
	
	// 게시글 수정
	@RequestMapping("board/updateBoard.do")
	public String updateBoard(BoardDto board) throws Exception {
		boardService.updateBoard(board);
		return "redirect:/board/openBoardList.do";
	}
	
	// 게시글 삭제
	@RequestMapping("board/deleteBoard.do")
	public String deleteBoard(@RequestParam("boardIdx") int boardIdx) throws Exception {
		boardService.deleteBoard(boardIdx);
		return "redirect:/board/openBoardList.do";
	}
}
